package com.ranim.meubles.service;

import com.ranim.meubles.entities.Role;
import com.ranim.meubles.entities.User;

public interface UserService {
    void deleteAllUsers();
    void deleteAllRoles();
    User saveUser(User user);
    User findUserByUsername(String username);
    Role addRole(Role role);
    User addRoleToUser(String username, String rolename);
}