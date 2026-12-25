package com.deepak.user_management_system.service;

import com.deepak.user_management_system.dto.UserDto;

public interface AuthService {

    public UserDto registerUser(UserDto userDto);
}
