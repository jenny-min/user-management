package com.example.user_management.controllers;

import com.example.user_management.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("users")
@RequiredArgsConstructor
public class UserController {
    private final UserService us;
    @GetMapping()
    public String loadUserManagerPage(Model model) {
        model.addAttribute("users", us.getAllUsers());
        return "UserManager";
    }

}
