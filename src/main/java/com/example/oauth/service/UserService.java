package com.example.oauth.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.oauth.model.User;
import com.example.oauth.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User saveOrUpdateUser(String name, String email,
                                 String provider, String providerId) {

        Optional<User> existingUser = userRepository.findByEmail(email);

        if (existingUser.isPresent()) {
            return existingUser.get();
        }

        User user = new User();               
        user.setName(name);
        user.setEmail(email);
        user.setProvider(provider);
        user.setProviderId(providerId);
               

        return userRepository.save(user);
    }

}
