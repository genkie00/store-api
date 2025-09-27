package com.project.store_api.service;

import com.project.store_api.dto.request.UserUpdateRequestDto;
import com.project.store_api.dto.response.UserResponseDto;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService {

    /**
     * Retrieves user details by email.
     *
     * @param email the email of the user
     * @return the user details as a UserResponseDto
     */
    UserResponseDto getUser(String email);

    /**
     * Updates the user's profile information.
     *
     * @param email the email of the user to update
     * @param requestDto the updated user information
     * @return the updated user details as a UserResponseDto
     */
    UserResponseDto updateUser(String email, UserUpdateRequestDto requestDto);

    /**
     * Changes the password of the user
     *
     * @param email
     * @param newPassword
     * @return
     */
    UserResponseDto changePassword(String email, String newPassword);

    /**
     * Deletes a user from the system by email.
     *
     * @param email the email of the user to delete
     */
    void deleteUser(String email);

}
