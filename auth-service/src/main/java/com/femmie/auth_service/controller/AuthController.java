package com.femmie.auth_service.controller;

import com.femmie.auth_service.dto.ApiResponseData;
import com.femmie.auth_service.dto.AuthDto;
import com.femmie.auth_service.dto.LoginDto;
import com.femmie.auth_service.dto.RegisterDto;
import com.femmie.auth_service.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Validated
@Slf4j
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponseData<AuthDto>> register(@Valid @RequestBody RegisterDto registerDto) {
        log.info("Registration request received for email: {}", registerDto.getEmail());

        ApiResponseData<AuthDto> response = authService.register(registerDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponseData<AuthDto>> login(
            @Valid @RequestBody LoginDto loginDto) {

        log.info("Login request received for email: {}", loginDto.getEmail());

        ApiResponseData<AuthDto> response = authService.login(loginDto);
        return ResponseEntity.ok(response);
    }


}
