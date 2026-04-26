package com.example.ESservice.service;


import com.example.ESservice.model.User;
import com.example.ESservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User register(User user){
    user.setCreditBalance(100);
    return userRepository.save(user);
    }

    public void deductCredit(User user, int amount){
        if(user.getCreditBalance() < amount){
            throw new RuntimeException("Insufficient credit");
        }

            user.setCreditBalance(user.getCreditBalance() - amount);
            userRepository.save(user);

    }
}
