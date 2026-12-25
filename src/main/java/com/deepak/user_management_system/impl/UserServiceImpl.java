package com.deepak.user_management_system.impl;

import com.deepak.user_management_system.dto.RoleDto;
import com.deepak.user_management_system.dto.UserDto;
import com.deepak.user_management_system.entity.User;
import com.deepak.user_management_system.exception.ResourceNotFoundException;
import com.deepak.user_management_system.repository.UserRepo;
import com.deepak.user_management_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;

    @Override
    public UserDto addUser(UserDto userDto) {

        User user = new User();
        user.setId(userDto.getId());
        user.setUserName(userDto.getUserName());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setEnabled(userDto.isEnabled());
        User addedUser = userRepo.save(user);

        return convertToDto(addedUser);
    }

    @Override
    public UserDto updateUser(UUID id, UserDto userDto) {

        User existingUser = userRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        existingUser.setUserName(userDto.getUserName());
        existingUser.setEmail(userDto.getEmail());
        existingUser.setPassword(userDto.getPassword());
        existingUser.setEnabled(userDto.isEnabled());

        User updateUser = userRepo.save(existingUser);

        return convertToDto(updateUser);
    }

    @Override
    public UserDto getUserById(UUID id) {

        UserDto userDto = new UserDto();

        User user = userRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("User Not Found !!!"));
        return  convertToDto(user);
    }

    @Override
    public void deleteUserById(UUID id) {

        userRepo.deleteById(id);

    }

    @Override
    public List<UserDto> getAllUser() {

        List<UserDto> userDtoList = new ArrayList<>();
        List<User> userList = userRepo.findAll();

        for(User user : userList){
            UserDto  userDto = convertToDto(user);
            userDtoList.add(userDto);
        }

        return userDtoList;
    }

    @Override
    public UserDto getUserByEmail(String email) {

        User user = userRepo.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Invalid Email or Password !!!"));
        return convertToDto(user);
    }


    private UserDto convertToDto(User user) {

        UserDto dto = new UserDto();

        dto.setId(user.getId());
        dto.setUserName(user.getUsername());
        dto.setPassword(user.getPassword());
        dto.setEmail(user.getEmail());

        dto.setEnabled(user.isEnabled());

        dto.setCreatedAt(user.getCreatedAt());
        dto.setUpdatedAt(user.getUpdatedAt());
        if (user.getRoles() != null) {
            Set<RoleDto> roleDtos = user.getRoles().stream()
                    .map(role -> new RoleDto(role.getId(), role.getName()))
                    .collect(Collectors.toSet());
            dto.setRoles(roleDtos);
        }

        return dto;
    }


}
