package net.tayebi.jpa_enset.service;

import net.tayebi.jpa_enset.entities.*;

public interface UserService {
    User addNewUser(User user);
    Role addNewRole(Role role);
    User findUserByUsername(String username);
    Role findRoleByRoleName(String roleName);
    void addRoleToUser(String username, String roleName);
    User authenticate(String username,String password);
}
