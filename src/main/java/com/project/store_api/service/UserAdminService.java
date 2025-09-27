package com.project.store_api.service;

import com.project.store_api.dto.response.UserResponseDto;

import java.util.List;

public interface UserAdminService {
    List<UserResponseDto> getAllUsers();
    void deleteUser(Long id);
}
