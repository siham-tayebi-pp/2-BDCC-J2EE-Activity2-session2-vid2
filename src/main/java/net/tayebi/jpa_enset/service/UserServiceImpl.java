package net.tayebi.jpa_enset.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import net.tayebi.jpa_enset.Repositories.RoleRepository;
import net.tayebi.jpa_enset.Repositories.UserRepository;
import net.tayebi.jpa_enset.entities.Role;
import net.tayebi.jpa_enset.entities.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

// Compomnent c genral ms ici service car c couche metier
@Service
@Transactional
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;
    private RoleRepository roleRepository;
    //Injection via constructeu @Autowired ou avec contructeru avec param ou les annotations

    @Override
    public User addNewUser(User user) {
        user.setUserId(UUID.randomUUID().toString());
        return userRepository.save(user);
    }

    @Override
    public Role addNewRole(Role role) {
        return roleRepository.save(role);
    }

    @Override
    public User findUserByUsername(String username) {

        return userRepository.findUserByUsername(username);
    }

    @Override
    public Role findRoleByRoleName(String roleName) {

        return roleRepository.findRoleByRoleName(roleName);
    }

    @Override
    public void addRoleToUser(String username, String roleName) {

         User user= this.findUserByUsername(username);
         Role role = this.findRoleByRoleName(roleName);
         if (user.getRoles() != null){
          user.getRoles().add(role);// c pas la peine de mette save car on a mis treansactionel si tt c bon il va lui meme lajouter et tt ce que vous faites xdnas lobj se fait auto dans la bd
          role.getUsers().add(user);
         }
    }

    @Override
    public User authenticate(String username, String password) {
        User user=userRepository.findUserByUsername(username);
        if (user==null){throw new RuntimeException("Bad credentials"); }
        if (user.getPassword().equals(password)){
            return user;
        }
        throw  new RuntimeException("Bad  credentials");
    }


}
