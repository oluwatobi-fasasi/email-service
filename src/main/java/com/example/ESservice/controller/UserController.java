package com.example.ESservice.controller;

import com.example.ESservice.model.User;
import com.example.ESservice.repository.UserRepository;
import com.example.ESservice.service.EmailService;
import com.example.ESservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor


public class UserController {
    private  final UserService userService;
    private final UserRepository userRepository;
    private final EmailService emailService;

    @PostMapping("/register")
    public User register(@RequestBody User user){
        return userService.register(user);
    }

    @PostMapping("/send-email")
    public  String sendEmail (@RequestParam Long userId,
                              @RequestParam String to,
                              @RequestParam String subject,
                              @RequestParam String body){
        User user = userRepository.findById(userId).orElseThrow();

        userService.deductCredit(user, 1);
        emailService.sendEmail(to, subject, body);

        return "Email Sent";
    }

}