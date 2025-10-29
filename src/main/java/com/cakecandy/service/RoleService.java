package com.cakecandy.service;

import java.util.List;
import java.util.Optional;

import com.cakecandy.entity.Role;

public interface RoleService {
  List<Role> getAllRoles();
  Optional<Role> getRoleById(Long id);
  Role createRole(Role role);
  Role updateRole(Long id, Role role);
  void deleteRole(Long id);
}
