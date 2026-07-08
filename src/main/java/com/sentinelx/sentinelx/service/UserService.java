package com.sentinelx.sentinelx.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.sentinelx.sentinelx.entity.User;
import com.sentinelx.sentinelx.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private BCryptPasswordEncoder encoder;

    public User saveUser(User user) {

        user.setPassword(
                encoder.encode(user.getPassword()));

        return repository.save(user);

    }

    public User getUserByEmail(String email) {

        return repository.findByEmail(email);

    }

}