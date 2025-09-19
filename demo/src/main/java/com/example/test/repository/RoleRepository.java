package com.example.test.repository;


import com.example.test.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


//JPA sql
public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}
