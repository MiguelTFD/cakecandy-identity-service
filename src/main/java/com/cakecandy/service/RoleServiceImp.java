package com.cakecandy.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cakecandy.entity.Role;
import com.cakecandy.repository.RoleRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleServiceImp implements RoleService {

  private final RoleRepository roleRepository;

  @Override
  public List<Role> getAllRoles() {
    return roleRepository.findAll();
  }

  @Override
  public Optional<Role> getRoleById(Long id) {
    return roleRepository.findById(id);
  }

  @Override
  public Role createRole(Role role) {
    return roleRepository.save(role);
  }

  @Override
  public Role updateRole(Long id, Role role) {
    Optional<Role> roleOpt = roleRepository.findById(id);
    if (!roleOpt.isPresent()) {
      throw new RuntimeException("Role not found with ID: " + id);
    }

    Role currentRole = roleOpt.get();
    currentRole.setRoleName(role.getRoleName());
    return roleRepository.save(currentRole);
  }

  @Override
  public void deleteRole(Long id) {
    if (!roleRepository.existsById(id)) {
      throw new RuntimeException("Role not found with ID :" + id);
    }

    roleRepository.deleteById(id);
  }

}
