package com.project.store_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RefreshRequestDto {

    @NotBlank(message = "Refresh token is required.")
    private String refreshToken;
}
