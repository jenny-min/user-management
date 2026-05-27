package com.example.user_management.services;

import com.example.user_management.models.User;
import com.example.user_management.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository ur;

    public List<User> getAllUsers() {
        return ur.findAll();
    }

    public User createUser(User user) {
        return ur.save(user);
    }
}
