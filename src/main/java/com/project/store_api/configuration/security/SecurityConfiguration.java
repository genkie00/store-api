package com.project.store_api.configuration.security;

import com.project.store_api.enums.Role;
import com.project.store_api.service.UserService;
import com.project.store_api.service.impl.UserDetailsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfiguration {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    private final UserDetailsService userDetailsService;

    /**
     * Defines the security filter chain which handles HTTP request security.
     * @param http HttpSecurity object to configure security behavior
     * @return Configured SecurityFilterChain
     * @throws Exception in case of misconfiguration
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
                                                   JwtAuthEntryPoint entryPoint,
                                                   JwtAccessDeniedHandler accessDeniedHandler) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable) // Disable CSRF because JWT is used for authentication
                .exceptionHandling( ex -> ex
                        .authenticationEntryPoint(entryPoint)       // 401 handler
                        .accessDeniedHandler(accessDeniedHandler))  // 403 handler
                .authorizeHttpRequests( auth -> auth
                        // Public endpoints (no authentication required)
                        .requestMatchers("/auth/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/products", "/products/{id}", "/categories").permitAll()
                        // Admin only
                        .requestMatchers("/admin/**", "orders/all").hasAnyAuthority(Role.ADMIN.name())
                        .requestMatchers(HttpMethod.POST, "/products", "/categories").hasAnyAuthority(Role.ADMIN.name())
                        .requestMatchers(HttpMethod.PUT,"/products/{id}", "/categories/{id}").hasAnyAuthority(Role.ADMIN.name())
                        .requestMatchers(HttpMethod.DELETE,"/products/{id}", "/categories/{id}").hasAnyAuthority(Role.ADMIN.name())
                        .requestMatchers(HttpMethod.PUT, "/orders").hasAnyAuthority(Role.ADMIN.name())
                        // User or Admin
                        .requestMatchers("/user/**").hasAnyAuthority(Role.USER.name(),Role.ADMIN.name()) // USER and ADMIN role can access
                        // User only
                        .requestMatchers("/cart").hasAnyAuthority(Role.USER.name())
                        .requestMatchers("/orders").hasAnyAuthority(Role.USER.name())
                        .requestMatchers("/payments").hasAnyAuthority(Role.USER.name())
                        // others
                        .anyRequest().authenticated()) // All other endpoints require authentication
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // Make the session stateless
                .authenticationProvider(authenticationProvider()) // Register the authentication provider
                .addFilterBefore(jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class) // Add the custom JWT authentication filter before Spring's default UsernamePasswordAuthenticationFilter
                .build();
    }

    /**
     * Configures the authentication provider that retrieves user details from the database.
     * Uses BCrypt for password hashing.
     * @return AuthenticationProvider
     */
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
        authenticationProvider.setUserDetailsService(userDetailsService);
        authenticationProvider.setPasswordEncoder(passwordEncoder());
        return authenticationProvider;
    }

    /**
     * BCrypt password encoder bean for secure password hashing.
     * @return PasswordEncoder
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Provides the AuthenticationManager bean, which is required for authentication.
     * @param configuration AuthenticationConfiguration provided by Spring
     * @return AuthenticationManager
     * @throws Exception in case of misconfiguration
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}
