package com.silo.warehouse_management.service;

import com.silo.warehouse_management.entity.User;
import com.silo.warehouse_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    // ============  METHOD TO CREATE A USER ============ //
    public User createUser(User user) {
        if (user.getFirstName() == null || user.getFirstName().trim().isEmpty()) {
            throw new IllegalArgumentException("First Name is required");
        }
        if (user.getLastName() == null || user.getLastName().trim().isEmpty()) {
            throw new IllegalArgumentException("Last Name is required");
        }
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            throw new IllegalArgumentException("Password is required");
        }

        String email = user.getEmail().trim().toLowerCase();   // "A@x.com" and "a@x.com" are the same email
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already exists");
        }

        user.setFirstName(user.getFirstName().trim());
        user.setLastName(user.getLastName().trim());
        user.setEmail(email);
        user.setUserId(null);   // always a new row
        // TODO: hash the password before saving (we agreed to do this later)
        return userRepository.save(user);
    }

    // ============  METHOD TO GET ALL USERS ============ //
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
