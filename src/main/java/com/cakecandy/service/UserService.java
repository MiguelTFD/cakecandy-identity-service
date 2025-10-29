package com.cakecandy.service;

import java.util.List;

import com.cakecandy.dto.user.UserRequestDto;
import com.cakecandy.dto.user.UserResponseDto;

public interface UserService {
  UserResponseDto createUser(UserRequestDto requestDto);
  UserResponseDto getUserById(Long id);
  List<UserResponseDto> getAllUsers();
  UserResponseDto updateUser(Long id, UserRequestDto requestDto);
  void deleteUser(Long id);
}
