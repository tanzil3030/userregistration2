package com.cts.pms.service;

import com.cts.pms.dto.UserDto;
import com.cts.pms.dto.UserResponseDto;

import java.util.List;

public interface UserService {
    UserResponseDto createUser(UserDto userDto);
    List<UserResponseDto> getAllUsers();
    UserResponseDto getUserById(Long id);
    UserResponseDto updateUser(Long id, UserDto userDto);
    void deleteUser(Long id);
}