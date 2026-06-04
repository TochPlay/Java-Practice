package com.example.supplychain.mapper;

import com.example.supplychain.dto.UserDto;
import com.example.supplychain.entity.User;

public class UserMapper {

    public static UserDto toDto(User user) {

        return new UserDto(
                user.getId(),
                user.getEmail(),
                user.getPassword(),
                user.getRole()
        );
    }

    public static User toEntity(UserDto dto) {

        User user = new User();

        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setRole(dto.getRole());

        return user;
    }
}