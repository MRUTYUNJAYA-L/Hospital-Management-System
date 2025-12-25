package com.example.hospitalmanagement.controller;

import com.example.hospitalmanagement.Security.AuthService;
import com.example.hospitalmanagement.dto.LoginRequestDto;
import com.example.hospitalmanagement.dto.LoginResponseDto;
import com.example.hospitalmanagement.dto.SignUpRequestDto;
import com.example.hospitalmanagement.dto.SignupResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody SignUpRequestDto signupRequestDto){
        return ResponseEntity.ok(authService.signup(signupRequestDto));
    }
}
