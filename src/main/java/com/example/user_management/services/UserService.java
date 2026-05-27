package com.example.user_management.services;

import com.example.user_management.models.User;
import com.example.user_management.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository ur;

    public List<User> getAllUsers() {
        return ur.findAll();
    }

    public User createUser(User newUser) {
        return ur.save(newUser);
    }

    public void deleteUser(Long id) {
        ur.deleteById(id);
    }
}
