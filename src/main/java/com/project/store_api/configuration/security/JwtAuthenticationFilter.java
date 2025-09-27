package com.project.store_api.configuration.security;

import com.project.store_api.dto.response.ErrorResponseDto;
import com.project.store_api.exception.InvalidTokenException;
import com.project.store_api.exception.TokenExpiredException;
import com.project.store_api.service.JwtService;
import com.project.store_api.service.UserService;
import com.project.store_api.service.impl.UserDetailsServiceImpl;
import com.project.store_api.util.ErrorResponseUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    private final UserDetailsService userDetailsService;

    /**
     * This method intercepts every HTTP request once (due to OncePerRequestFilter)
     * and checks if a valid JWT token is provided in the Authorization header.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        // Extract the "Authorization" header from the request
        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String userEmail;

        // If the header is missing OR doesn't start with "Bearer ", skip authentication and move to next filter
        if (StringUtils.isEmpty(authHeader) || !StringUtils.startsWith(authHeader, "Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Remove "Bearer " prefix (first 7 characters) to get the token
        jwt = authHeader.substring(7);

        try {

            // Extract the username/email from the token
            userEmail = jwtService.extractUserName(jwt);

            // If we have a username AND the user is not yet authenticated in this request
            if (StringUtils.isNotEmpty(userEmail) && SecurityContextHolder.getContext().getAuthentication() == null) {
                // Load user details from DB
                UserDetails userDetails = userDetailsService.loadUserByUsername(userEmail);

                // Validate the token with the loaded user details
                if (jwtService.isTokenValid(jwt, userDetails)) {
                    SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
                    // Create an authentication token for Spring Security
                    UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(
                            userDetails, null, userDetails.getAuthorities()
                    );

                    // Attach additional request details (IP, session ID, etc.)
                    token.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    // Set the authentication in the context
                    securityContext.setAuthentication(token);
                    SecurityContextHolder.setContext(securityContext);
                }
            }
        } catch (TokenExpiredException ex) {
            ErrorResponseUtil.send(response, HttpStatus.UNAUTHORIZED, ex.getMessage());
            return;
        } catch (InvalidTokenException ex) {
            ErrorResponseUtil.send(response, HttpStatus.UNAUTHORIZED, ex.getMessage());
            return;
        }
        // Continue with the filter chain (pass the request along)
        filterChain.doFilter(request, response);
    }
}
