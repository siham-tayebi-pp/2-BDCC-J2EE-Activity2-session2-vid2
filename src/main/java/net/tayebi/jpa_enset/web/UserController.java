package net.tayebi.jpa_enset.web;

import net.tayebi.jpa_enset.entities.User;
import net.tayebi.jpa_enset.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping("/users/{username}")
    public User user(@PathVariable String username) {//param qui vient dans le path
        return userService.findUserByUsername(username);

    }

}
