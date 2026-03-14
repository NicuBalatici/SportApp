package com.example.sportapp.controller;

import com.example.sportapp.model.User;
import com.example.sportapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;


    @PostMapping("/signup")
    public String registerUser(@RequestParam String fullname,
                               @RequestParam String email,
                               @RequestParam String password,
                               @RequestParam String confirmPassword) {

        if(!password.equals(confirmPassword)){
            return "signup";
        }

        User newUser = new User();
        newUser.setFullName(fullname);
        newUser.setEmail(email);
        newUser.setPassword(password);

        userRepository.save(newUser);

        return "redirect:/login";
    }

    @GetMapping("/signup")
    public String showSignupPage() {
        return "signup";
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "index";
    }
}