package com.femmie.auth_service.service;

import com.femmie.auth_service.dto.*;
import com.femmie.auth_service.exceptions.EmailAlreadyExistsException;
import com.femmie.auth_service.exceptions.InvalidCredentialsException;
import com.femmie.auth_service.exceptions.UserNotFoundException;
import com.femmie.auth_service.model.User;
import com.femmie.auth_service.repository.UserRepository;
import com.femmie.auth_service.security.JwtService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;



    public ApiResponseData<AuthDto> register(RegisterDto registerDto) {
        log.info("Attempting to register user with email: {}", registerDto.getEmail());

        if (userRepository.existsByEmail(registerDto.getEmail())) {
            throw new EmailAlreadyExistsException(
                    "User with email " + registerDto.getEmail() + " already exists"
            );
        }

        User user = User.builder()
                .email(registerDto.getEmail())
                .password(passwordEncoder.encode(registerDto.getPassword()))
                .username(registerDto.getUsername())
                .role(registerDto.getRole())
                .build();

        User savedUser = userRepository.save(user);

        String token = jwtService.generateToken(savedUser);

        UserProfileDto userProfileDto = UserProfileDto.builder()
                .id(savedUser.getId())
                .email(savedUser.getEmail())
                .username(savedUser.getUsername())
                .role(savedUser.getRole())
                .build();

        AuthDto authDto = AuthDto.builder()
                .token(token)
                .userProfileDto(userProfileDto)
                .build();

        return  ApiResponseData.<AuthDto>builder()
                .success(true)
                .message("User registered successfully")
                .data(authDto)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public ApiResponseData<AuthDto> login(LoginDto loginDto) {
        log.info("Attempting login for email: {}", loginDto.getEmail());
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginDto.getEmail(),
                            loginDto.getPassword()
                    )
            );
        } catch (BadCredentialsException ex) {
            log.warn("Invalid login attempt for email: {}", loginDto.getEmail());
            throw new InvalidCredentialsException("Invalid email or password");
        }
        User user = userRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        String jwtToken = jwtService.generateToken(user);

        UserProfileDto userProfile = UserProfileDto.builder()
                .id(user.getId())
                .email(user.getEmail())
                .username(user.getUsername())
                .role(user.getRole())
                .build();

        AuthDto authDto = AuthDto.builder()
                .token(jwtToken)
                .userProfileDto(userProfile)
                .build();

        return ApiResponseData.<AuthDto>builder()
                .success(true)
                .message("Login successful")
                .data(authDto)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
