package com.example.user_management.controllers;

import com.example.user_management.models.User;
import com.example.user_management.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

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
        return "redirect:/users";
    }

    @GetMapping()
    public String loadUserManagerPage(Model model) {
        model.addAttribute("users", us.getAllUsers());
        return "UserManager";
    }

    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        us.deleteUser(id);
        return "redirect:/users";
    }

    @GetMapping("/update/{id}")
    public String updateUser(@PathVariable("id") Long id, Model model) {
        Optional<User> userOptional = us.getUserById(id);
        userOptional.ifPresent(updateUser -> model.addAttribute("updateUser", updateUser));
        return "FormUpdateUser";
    }

    @PostMapping("save")
    public String saveUpdateUser(@ModelAttribute("updateUser") User user) {
        us.createUser(user);
        return "redirect:/users";
    }
}
