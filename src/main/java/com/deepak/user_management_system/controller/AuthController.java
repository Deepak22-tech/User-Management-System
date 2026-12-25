package com.deepak.user_management_system.controller;

import com.deepak.user_management_system.dto.LoginRequest;
import com.deepak.user_management_system.dto.TokenResponse;
import com.deepak.user_management_system.dto.UserDto;
import com.deepak.user_management_system.impl.AuthServiceImpl;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@AllArgsConstructor
public class AuthController {

    private final AuthServiceImpl authService;

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest loginRequest){

        Authentication authenticate = authService.authenticate(loginRequest);

        TokenResponse response = authService.generateToken(loginRequest);


        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<UserDto> registerUser(@Valid @RequestBody UserDto userDto){

        UserDto response = authService.registerUser(userDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

}
