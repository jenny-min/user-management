package com.example.user_management.services;

import com.example.user_management.models.User;
import com.example.user_management.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    public Optional<User> getUserById(Long id) {
        return ur.findById(id);
    }
}
