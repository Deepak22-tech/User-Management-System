package com.deepak.user_management_system.impl;

import com.deepak.user_management_system.dto.LoginRequest;
import com.deepak.user_management_system.dto.TokenResponse;
import com.deepak.user_management_system.dto.UserDto;
import com.deepak.user_management_system.entity.RefreshToken;
import com.deepak.user_management_system.entity.User;
import com.deepak.user_management_system.repository.RefreshTokenRepo;
import com.deepak.user_management_system.repository.UserRepo;
import com.deepak.user_management_system.security.JwtService;
import com.deepak.user_management_system.service.AuthService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserServiceImpl userService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final UserRepo userRepo;
    private final JwtService jwtService;
    private final ModelMapper mapper;
    private final RefreshTokenRepo refreshTokenRepo;

    @Override
    public UserDto registerUser(UserDto userDto) {

        userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));
        return userService.addUser(userDto);

    }

    public Authentication authenticate(LoginRequest loginRequest) {

        try {
            return authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password()));
        } catch (Exception e) {
            throw new BadCredentialsException("Invalid username or password !!");
        }
    }

    public TokenResponse generateToken(LoginRequest loginRequest){

        User user = userRepo.findByEmail(loginRequest.email()).orElseThrow(() -> new BadCredentialsException("Invalid Username or Password"));

        if(!user.isEnabled()){
            throw new DisabledException("User is not enabled!!!");
        }
        String accessToken = jwtService.generateAccessToken(user);

        String jti = UUID.randomUUID().toString();
        var refreshTokenObj = RefreshToken.builder()
                .jti(jti)
                .user(user)
                .createdAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(jwtService.getRefreshTtlSecond()))
                .revoked(false)
                .build();

        refreshTokenRepo.save(refreshTokenObj);
        String refreshToken = jwtService.generateRefreshToken(user, refreshTokenObj.getJti());


        return TokenResponse.of(accessToken, refreshToken, jwtService.getAccessTtlSecond(), mapper.map(user, UserDto.class));
    }


}
