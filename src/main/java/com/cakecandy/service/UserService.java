package com.cakecandy.service;

import java.util.List;
import java.util.Optional;

import com.cakecandy.entity.User;

public interface UserService {
  List<User> getAllUsers();
  Optional<User> getUserById(Long id);
  User createUser(User role);
  User updateUser(Long id, User role);
  void deleteUser(Long id);
}
