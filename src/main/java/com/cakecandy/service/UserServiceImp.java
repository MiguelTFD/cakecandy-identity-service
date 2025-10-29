package com.cakecandy.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cakecandy.entity.User;
import com.cakecandy.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImp implements UserService {

  private final UserRepository userRepository;

  @Override
  public List<User> getAllUsers() {
    return userRepository.findAll();
  }

  @Override
  public Optional<User> getUserById(Long id) {
    return userRepository.findById(id);
  }

  @Override
  public User createUser(User user) {
    return userRepository.save(user);
  }

  @Override
  public User updateUser(Long id, User user) {
    Optional<User> userOpt = userRepository.findById(id);
    if (!userOpt.isPresent()) {
      throw new RuntimeException("User not found with ID: " + id);
    }

    User currentUser = userOpt.get();
    currentUser.setUserEmail(user.getUserEmail());
    currentUser.setUserPassword(user.getUserPassword());
    currentUser.setUserFirstName(user.getUserFirstName());
    currentUser.setUserLastName(user.getUserLastName());
    currentUser.setPhone(user.getPhone());
    return userRepository.save(currentUser);
  }

  @Override
  public void deleteUser(Long id) {
    if (!userRepository.existsById(id)) {
      throw new RuntimeException("User not found with ID :" + id);
    }

    userRepository.deleteById(id);
  }

}
