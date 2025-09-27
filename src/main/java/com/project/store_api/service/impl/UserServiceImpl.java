package com.project.store_api.service.impl;

import com.project.store_api.dto.request.UserUpdateRequestDto;
import com.project.store_api.dto.response.UserResponseDto;
import com.project.store_api.entity.User;
import com.project.store_api.exception.NoChangeDetectedException;
import com.project.store_api.mapper.UserMapper;
import com.project.store_api.repository.UserRepository;
import com.project.store_api.service.UserService;
import com.project.store_api.util.EntityUpdatesUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;

    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponseDto getUser(String email) {
        return userMapper.toDto(getUserByEmail(email));
    }

    @Override
    public UserResponseDto updateUser(String email, UserUpdateRequestDto requestDto) {
        User user = getUserByEmail(email);
        Boolean hasUpdates = applyUserUpdates(user, requestDto);
        if (!hasUpdates) {
            throw new NoChangeDetectedException("No data changes were detected.");
        }
        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public UserResponseDto changePassword(String email, String newPassword) {
        User user = getUserByEmail(email);
        if (passwordEncoder.matches(user.getPassword(), newPassword)) {
            throw new NoChangeDetectedException("No data changes were detected.");
        }
        user.setPassword(passwordEncoder.encode(newPassword));
        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public void deleteUser(String email) {
        User user = getUserByEmail(email);
        userRepository.deleteById(user.getId());
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found."));
    }

    private Boolean applyUserUpdates(User user, UserUpdateRequestDto requestDto) {
        Boolean updated = false;

        updated |= EntityUpdatesUtil.updateIfChanged(user::getName, user::setName, requestDto.getName());
        updated |= EntityUpdatesUtil.updateIfChanged(user::getPhoneNumber, user::setPhoneNumber, requestDto.getPhoneNumber());
        return updated;
    }
}
