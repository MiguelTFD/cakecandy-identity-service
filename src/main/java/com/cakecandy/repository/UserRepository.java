package com.cakecandy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cakecandy.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
