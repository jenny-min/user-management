package com.example.user_management.controllers;

import com.example.user_management.models.User;
import com.example.user_management.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("users")
@RequiredArgsConstructor
public class UserController {
    private final UserService us;

    @GetMapping("/create")
    public String formNewUser(Model model) {
        model.addAttribute("user", new User());
        return "FormNewUser";
    }

    @PostMapping()
    public String saveUser(@ModelAttribute("user") User user) {
        us.createUser(user);
        System.out.println("save user" + user);
        return "redirect:/users";
    }

    @GetMapping()
    public String loadUserManagerPage(Model model) {
        model.addAttribute("users", us.getAllUsers());
        return "UserManager";
    }
}
