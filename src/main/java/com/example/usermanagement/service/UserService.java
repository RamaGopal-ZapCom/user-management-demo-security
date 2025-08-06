package com.example.usermanagement.service;

import com.example.usermanagement.dto.UserDto;
import java.util.Optional;


public interface UserService {
    UserDto createUser(UserDto userDto);
    Optional<UserDto> updateUser(Long userId, UserDto userDto);
}
