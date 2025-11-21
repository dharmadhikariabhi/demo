package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.LoginDto;
import com.example.demo.Dto.SignUpDto;
import com.example.demo.Repo.UserRepo;
import com.example.demo.customException.UserServiceException;
import com.example.demo.entity.User;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo repo;

    // ------------------ REGISTER USER ------------------
    @Override
    public User RegisterUser(SignUpDto dto) {

        if (repo.existsByEmail(dto.getEmail())) {
            throw new UserServiceException("Email already registered", HttpStatus.BAD_REQUEST);
        }

        if (repo.existsByUsername(dto.getUsername())) {
            throw new UserServiceException("Username already taken", HttpStatus.BAD_REQUEST);
        }

        User user = new User();
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword()); // TODO: encrypt password later

        return repo.save(user);
    }

    // ------------------ LOGIN USER ------------------
    @Override
    public String loginUser(LoginDto dto) {

        User user = repo.findByUsername(dto.getUsername())
                .orElseThrow(() -> new UserServiceException(
                        "Invalid username or password",
                        HttpStatus.BAD_REQUEST));

        if (!user.getPassword().equals(dto.getPassword())) {
            throw new UserServiceException("Invalid username or password", HttpStatus.BAD_REQUEST);
        }

        return "Login Successful";
    }

    // ------------------ GET USER BY USERNAME ------------------
    @Override
    public User getUser(String username) {
        return repo.findByUsername(username)
                .orElseThrow(() -> new UserServiceException(
                        "User not found",
                        HttpStatus.NOT_FOUND));
    }

    // ------------------ GET ALL USERS ------------------
    @Override
    public List<User> getAllUser() {
        return repo.findAll();
    }
}
