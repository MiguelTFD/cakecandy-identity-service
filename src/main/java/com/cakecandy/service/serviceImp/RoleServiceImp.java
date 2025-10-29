package com.cakecandy.service.serviceImp;

import com.cakecandy.dto.role.RoleRequestDto;
import com.cakecandy.dto.role.RoleResponseDto;
import com.cakecandy.entity.Role;
import com.cakecandy.mapper.role.RoleMapper;
import com.cakecandy.repository.RoleRepository;
import com.cakecandy.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleServiceImp implements RoleService {

  private final RoleRepository roleRepository;
  private final RoleMapper roleMapper;

  @Override
  public RoleResponseDto createRole(RoleRequestDto requestDto) {
    Role role = roleMapper.toRoleEntity(requestDto);
    role = roleRepository.save(role);
    return roleMapper.responseDto(role);
  }

  @Override
  public RoleResponseDto getRoleById(Long id) {
    Role role = roleRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Role not found"));
    return roleMapper.responseDto(role);
  }

  @Override
  public List<RoleResponseDto> getAllRoles() {
    return roleRepository.findAll().stream()
        .map(roleMapper::responseDto)
        .collect(Collectors.toList());
  }

  @Override
  public RoleResponseDto updateRole(Long id, RoleRequestDto requestDto) {
    Role role = roleRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Role not found"));

    role.setName(requestDto.getName());

    return roleMapper.responseDto(roleRepository.save(role));
  }

  @Override
  public void deleteRole(Long id) {
    if (!roleRepository.existsById(id)) {
      throw new RuntimeException("Role not found");
    }
    roleRepository.deleteById(id);
  }
}
