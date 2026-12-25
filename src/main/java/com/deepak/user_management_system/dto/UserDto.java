package com.deepak.user_management_system.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    private UUID id;

    @NotBlank(message = "username can't be empty")
    private String userName;

    @NotBlank(message = "email can't be empty")
    private String email;

    private String password;

    private boolean enabled;
    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();
    private Set<RoleDto> roles = new HashSet<>();

}


