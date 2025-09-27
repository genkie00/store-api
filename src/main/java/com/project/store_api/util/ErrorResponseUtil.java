package com.project.store_api.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.store_api.dto.response.ErrorResponseDto;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;

import java.io.IOException;
import java.time.LocalDateTime;

public class ErrorResponseUtil {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static void send(HttpServletResponse response, HttpStatus status, String message) throws IOException {
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                LocalDateTime.now().toString(),
                status.value(),
                status.getReasonPhrase(),
                message
        );

        response.setStatus(status.value());
        response.setContentType("application/json");
        mapper.writeValue(response.getWriter(), errorResponse);
    }
}
