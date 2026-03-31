package com.ranim.meubles.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ranim.meubles.entities.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByRole(String role);
}