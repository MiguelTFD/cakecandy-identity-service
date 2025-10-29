package com.cakecandy.service.serviceImp;

import com.cakecandy.dto.user.UserRequestDto;
import com.cakecandy.dto.user.UserResponseDto;
import com.cakecandy.entity.Role;
import com.cakecandy.entity.User;
import com.cakecandy.mapper.user.UserMapper;
import com.cakecandy.repository.RoleRepository;
import com.cakecandy.repository.UserRepository;
import com.cakecandy.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImp implements UserService {

  private final UserRepository userRepository;
  private final RoleRepository roleRepository;
  private final UserMapper userMapper;

  @Override
  public UserResponseDto createUser(UserRequestDto requestDto) {
    Role role = roleRepository.findById(requestDto.getRoleId())
        .orElseThrow(() -> new RuntimeException("Role not found"));

    User user = userMapper.toUserEntity(requestDto, role);
    user = userRepository.save(user);
    return userMapper.responseDto(user);
  }

  @Override
  public UserResponseDto getUserById(Long id) {
    User user = userRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("User not found"));
    return userMapper.responseDto(user);
  }

  @Override
  public List<UserResponseDto> getAllUsers() {
    return userRepository.findAll().stream()
        .map(userMapper::responseDto)
        .collect(Collectors.toList());
  }

  @Override
  public UserResponseDto updateUser(Long id, UserRequestDto requestDto) {
    User user = userRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("User not found"));

    Role role = roleRepository.findById(requestDto.getRoleId())
        .orElseThrow(() -> new RuntimeException("User not found"));

    user.setUsername(requestDto.getUsername());
    user.setPassword(requestDto.getPassword());
    user.setFirstName(requestDto.getFirstName());
    user.setLastName(requestDto.getLastName());
    user.setPhone(requestDto.getPhone());
    user.setEmail(requestDto.getEmail());
    user.setRole(role);

    return userMapper.responseDto(userRepository.save(user));
  }

  @Override
  public void deleteUser(Long id) {
    if (!userRepository.existsById(id)) {
      throw new RuntimeException("User not found");
    }
    userRepository.deleteById(id);
  }
}
