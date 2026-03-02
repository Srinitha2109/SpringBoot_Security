package org.hartford.springsecurityjpa.controller;

import org.hartford.springsecurityjpa.utility.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public JwtResponse login(@RequestBody JwtRequest jwtRequest) {
        String username = jwtRequest.getUsername();
        String password = jwtRequest.getPassword();
        UsernamePasswordAuthenticationToken t = new UsernamePasswordAuthenticationToken(username, password);
        authManager.authenticate(t);
        return  new JwtResponse(jwtUtil.generateToken(username));
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello Secured API";
    }
}
