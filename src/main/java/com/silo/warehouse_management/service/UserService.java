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

    public User createUser(User user){
        if(user.getFirstName() == null || user.getFirstName().trim().isEmpty()){
            throw new IllegalArgumentException("FirstName is required");
        }

        if(user.getLastName() == null || user.getLastName().trim().isEmpty()){
            throw new IllegalArgumentException("LastName is required");
        }

        return userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

}
