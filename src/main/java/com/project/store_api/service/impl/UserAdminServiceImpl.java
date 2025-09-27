package com.project.store_api.service.impl;

import com.project.store_api.dto.response.UserResponseDto;
import com.project.store_api.entity.User;
import com.project.store_api.mapper.UserMapper;
import com.project.store_api.repository.UserRepository;
import com.project.store_api.service.UserAdminService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserAdminServiceImpl implements UserAdminService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;

    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDto)
                .toList();
    }

    public void deleteUser(Long id) {
        userRepository.findById(id)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with id: " + id));
        userRepository.deleteById(id);
    }
}
