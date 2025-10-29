package com.cakecandy.service;

import com.cakecandy.dto.role.RoleRequestDto;
import com.cakecandy.dto.role.RoleResponseDto;

import java.util.List;

public interface RoleService {
  RoleResponseDto createRole(RoleRequestDto requestDto);
  RoleResponseDto getRoleById(Long id);
  List<RoleResponseDto> getAllRoles();
  RoleResponseDto updateRole(Long id, RoleRequestDto requestDto);
  void deleteRole(Long id);
}
