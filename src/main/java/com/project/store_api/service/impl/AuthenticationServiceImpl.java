package com.project.store_api.service.impl;

import com.project.store_api.dto.request.RefreshRequestDto;
import com.project.store_api.dto.request.SignInRequestDto;
import com.project.store_api.dto.request.SignUpRequestDto;
import com.project.store_api.dto.response.RefreshResponseDto;
import com.project.store_api.dto.response.SignInResponseDto;
import com.project.store_api.dto.response.UserResponseDto;
import com.project.store_api.entity.User;
import com.project.store_api.enums.Role;
import com.project.store_api.mapper.UserMapper;
import com.project.store_api.repository.UserRepository;
import com.project.store_api.service.AuthenticationService;
import com.project.store_api.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    private final UserMapper userMapper;

    @Override
    public UserResponseDto signUp(SignUpRequestDto requestDto) {
        User user = new User();
        user.setEmail(requestDto.getEmail());
        user.setName(requestDto.getName());
        user.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        user.setPhoneNumber(requestDto.getPhoneNumber());
        user.setRole(Role.USER);
        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public SignInResponseDto signIn(SignInRequestDto requestDto) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(requestDto.getEmail(),
                requestDto.getPassword()));
        User user = userRepository.findByEmail(requestDto.getEmail()).orElseThrow(() ->
                new IllegalArgumentException("Invalid email or password."));
        String token = jwtService.generateToken(user);
        String refreshToken = jwtService.generateRefreshToken(new HashMap<>(), user);
        return new SignInResponseDto(token, refreshToken);
    }

    @Override
    public RefreshResponseDto refresh(RefreshRequestDto requestDto) {
        String username = jwtService.extractUserName(requestDto.getRefreshToken());
        User user = userRepository.findByEmail(username).orElseThrow(() ->
                new UsernameNotFoundException("Username not found."));
        if (jwtService.isTokenValid(requestDto.getRefreshToken(),user)) {
            String token = jwtService.generateToken(user);
            return new RefreshResponseDto(token);
        }
        return null;
    }

}
