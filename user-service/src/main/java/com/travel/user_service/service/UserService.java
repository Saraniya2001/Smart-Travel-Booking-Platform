package com.travel.user_service.service;

import com.travel.user_service.entity.User;
import com.travel.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public Optional<User> getUserById(Long userId) {
        return userRepository.findById(userId);
    }

    // You can call this in a @PostConstruct in the main app class if needed
    public void createSampleUsers() {
        if (userRepository.count() == 0) {
            userRepository.save(new User("Saraniya Sinnaththurai", "saraniya@gmail.com"));
            userRepository.save(new User("Arulandu Devan", "dev@gmail.com.com"));
        }
    }
}