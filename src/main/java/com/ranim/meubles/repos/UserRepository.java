package com.ranim.meubles.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ranim.meubles.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}