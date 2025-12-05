package com.codewithkarl.store;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final NotificationService notificationService;


    public UserService(UserRepository userRepository, NotificationService notificationService) {
        this.notificationService = notificationService;
        this.userRepository = userRepository;
    }

    public void registerUser(User user){
        if(userRepository.findByEmail(user.getEmail()) != null){
            throw new IllegalArgumentException("User already exists: " + user.getEmail());
        }

        userRepository.save(user);
        notificationService.send("Successfully registered", user.getEmail());
    }
}
