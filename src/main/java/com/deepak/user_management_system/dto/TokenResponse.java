package com.deepak.user_management_system.dto;

public record TokenResponse(
        String accessToken,
        String refreshToken,
        long expiredIn,
        String tokenType,
        UserDto user

) {

    public static TokenResponse of(String accessToken, String refreshToken, long expiredIn, UserDto user){
        return new TokenResponse(accessToken, refreshToken, expiredIn, "Bearer", user);
    }
}
