package com.project.store_api.service;

import com.project.store_api.dto.request.RefreshRequestDto;
import com.project.store_api.dto.request.SignInRequestDto;
import com.project.store_api.dto.request.SignUpRequestDto;
import com.project.store_api.dto.response.RefreshResponseDto;
import com.project.store_api.dto.response.SignInResponseDto;
import com.project.store_api.dto.response.UserResponseDto;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public interface AuthenticationService {

    /**
     * Registers a new user with a default role of USER.
     *
     * @param requestDto the sign-up request containing user details
     * @return the registered user as a SignUpResponseDto
     */
    UserResponseDto signUp(SignUpRequestDto requestDto);

    /**
     * Authenticates a user and generates a JWT access token and refresh token.
     *
     * @param requestDto the sign-in request containing email and password
     * @return the generated JWT tokens wrapped in a SignInResponseDto
     * @throws IllegalArgumentException if the email or password is invalid
     */
    SignInResponseDto signIn(SignInRequestDto requestDto);

    /**
     * Generates a new JWT access token using a valid refresh token.
     *
     * @param requestDto the refresh token request
     * @return a RefreshResponseDto containing the new access token,
     *         or null if the refresh token is invalid
     * @throws UsernameNotFoundException if the user is not found
     */
    RefreshResponseDto refresh(RefreshRequestDto requestDto);
}
