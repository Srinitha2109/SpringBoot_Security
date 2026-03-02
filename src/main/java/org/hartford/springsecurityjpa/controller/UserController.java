package org.hartford.springsecurityjpa.controller;

import org.hartford.springsecurityjpa.model.MyUser;
import org.hartford.springsecurityjpa.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public MyUser register(@RequestBody MyUser user) {
        return userService.saveUser(user);
    }
}
