package com.project.store_api.controller;

import com.project.store_api.dto.request.RefreshRequestDto;
import com.project.store_api.dto.request.SignInRequestDto;
import com.project.store_api.dto.request.SignUpRequestDto;
import com.project.store_api.dto.response.RefreshResponseDto;
import com.project.store_api.dto.response.SignInResponseDto;
import com.project.store_api.dto.response.UserResponseDto;
import com.project.store_api.service.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationService authenticationService;

    @PostMapping("/signup")
    public ResponseEntity<UserResponseDto> signUp(@Valid @RequestBody SignUpRequestDto requestDto) {
        return ResponseEntity.ok(authenticationService.signUp(requestDto));
    }

    @PostMapping("/signin")
    public ResponseEntity<SignInResponseDto> signIn(@Valid @RequestBody SignInRequestDto requestDto) {
        return ResponseEntity.ok(authenticationService.signIn(requestDto));
    }

    @PostMapping("/refresh")
    public ResponseEntity<RefreshResponseDto> refresh(@Valid @RequestBody RefreshRequestDto requestDto) {
        return ResponseEntity.ok(authenticationService.refresh(requestDto));
    }

}
