package com.deepak.user_management_system.service;

import com.deepak.user_management_system.dto.UserDto;

import java.util.List;
import java.util.UUID;

public interface UserService {

    public UserDto addUser(UserDto userDto);

    public UserDto updateUser(UUID id, UserDto userDto);

    public UserDto getUserById(UUID id);

    public void deleteUserById(UUID id);

    public List<UserDto> getAllUser();

    public UserDto getUserByEmail(String email);

}
