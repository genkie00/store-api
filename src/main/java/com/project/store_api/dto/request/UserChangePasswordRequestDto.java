package com.project.store_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserChangePasswordRequestDto {

    @NotBlank(message = "New password is required.")
    private String newPassword;
}
