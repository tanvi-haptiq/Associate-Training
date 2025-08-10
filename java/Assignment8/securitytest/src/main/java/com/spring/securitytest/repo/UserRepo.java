package com.spring.securitytest.repo;

import com.spring.securitytest.model.Users;
import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
//UserRepo
public interface UserRepo extends JpaRepository<Users, Integer>{
    Optional<Users> findByUsername(String username);

    Object findByUsername();
}