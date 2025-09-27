package com.project.store_api.configuration.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.store_api.dto.response.ErrorResponseDto;
import com.project.store_api.util.ErrorResponseUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JwtAuthEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) throws IOException {
        ErrorResponseUtil.send(response, HttpStatus.UNAUTHORIZED, "Authorization token is missing or invalid.");
    }
}
