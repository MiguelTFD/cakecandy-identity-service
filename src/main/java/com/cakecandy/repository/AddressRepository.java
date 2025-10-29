package com.cakecandy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cakecandy.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {
  List<Address> findAddressByUser_UserId(Long id);
}
