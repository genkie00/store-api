package com.project.store_api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
@AllArgsConstructor
public class ErrorResponseDto {

    private String timeStamp;

    private int status;

    private String error;

    private String message;

    public ErrorResponseDto(HttpStatus status, String message) {
        this.timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")).toString();
        this.status = status.value();
        this.error = status.getReasonPhrase();
        this.message = message;
    }
}
