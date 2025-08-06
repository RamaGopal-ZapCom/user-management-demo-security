package com.example.usermanagement.service.impl;

import com.example.usermanagement.dto.UserDto;
import com.example.usermanagement.exception.EmailAlreadyExistsException;
import com.example.usermanagement.model.User;
import com.example.usermanagement.repository.UserRepository;
import com.example.usermanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public UserDto createUser(UserDto userDto) {
        User user = new User();
        user.setFullName(userDto.getFullName());
        user.setEmail(userDto.getEmail());
        user.setRole(userDto.getRole());
        user.setPropertyId(userDto.getPropertyId());
        //user.setDepartmentIds(userDto.getDepartmentIds() != null ? userDto.getDepartmentIds() : Set.of());
        user.setDepartmentIds(userDto.getDepartmentIds() != null
                ? userDto.getDepartmentIds()
                : Collections.emptySet());
        user.setStatus(userDto.getStatus() != null ? userDto.getStatus() : com.example.usermanagement.model.Status.ACTIVE);

        String hashedPassword = passwordEncoder.encode(userDto.getPassword());
        user.setPasswordHash(hashedPassword);

        if (userRepository.findByEmail(userDto.getEmail()).isPresent()) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        User savedUser = userRepository.save(user);

        userDto.setUserId(savedUser.getUserId());
        userDto.setPassword(null);
        return userDto;
    }

    @Override
    public Optional<UserDto> updateUser(Long userId, UserDto userDto) {
        Optional<User> optUser = userRepository.findById(userId);
        if (!optUser.isPresent()) {
            return Optional.empty();
        }
        User user = optUser.get();

        if (userDto.getFullName() != null) user.setFullName(userDto.getFullName());
        if (userDto.getEmail() != null) user.setEmail(userDto.getEmail());
        if (userDto.getRole() != null) user.setRole(userDto.getRole());
        if (userDto.getPropertyId() != null) user.setPropertyId(userDto.getPropertyId());
        if (userDto.getDepartmentIds() != null) user.setDepartmentIds(userDto.getDepartmentIds());
        if (userDto.getStatus() != null) user.setStatus(userDto.getStatus());

        if (userDto.getPassword() != null && !userDto.getPassword().trim().isEmpty()) {
            user.setPasswordHash(passwordEncoder.encode(userDto.getPassword()));
        }

        User savedUser = userRepository.save(user);

        userDto.setUserId(savedUser.getUserId());
        userDto.setPassword(null);
        return Optional.of(userDto);
    }
}
