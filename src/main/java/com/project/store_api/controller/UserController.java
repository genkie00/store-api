package com.project.store_api.controller;

import com.project.store_api.dto.request.UserChangePasswordRequestDto;
import com.project.store_api.dto.request.UserUpdateRequestDto;
import com.project.store_api.dto.response.UserResponseDto;
import com.project.store_api.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> getUser(Authentication authentication) {
        return ResponseEntity.ok(userService.getUser(authentication.getName()));
    }

    @PutMapping("/me")
    public ResponseEntity<UserResponseDto> updateUser(Authentication authentication,
                                                      @Valid @RequestBody UserUpdateRequestDto requestDto) {
        return ResponseEntity.ok(userService.updateUser(authentication.getName(), requestDto));
    }

    @DeleteMapping("/me")
    public ResponseEntity<Void> deleteUser(Authentication authentication) {
        userService.deleteUser(authentication.getName());
        return ResponseEntity.ok().build();
    }

    @PutMapping("/me/password")
    public ResponseEntity<UserResponseDto> changePassword(Authentication authentication,
                                                          @Valid @RequestBody UserChangePasswordRequestDto requestDto) {
        return ResponseEntity.ok(userService.changePassword(authentication.getName(), requestDto.getNewPassword()));
    }
}
