package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.LoginDto;
import com.example.demo.Dto.SignUpDto;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;

@RestController
public class UserController {
	@Autowired
    private UserService userService;


    @PostMapping("register")
    public ResponseEntity<User> registerUser(@RequestBody SignUpDto dto) {
         userService.RegisterUser(dto);
        return new ResponseEntity("user register Succesfully",HttpStatus.CREATED);
    }


    @PostMapping("login")
    public ResponseEntity<String> loginUser(@RequestBody LoginDto dto) {
        userService.loginUser(dto);
        return new ResponseEntity("login succesfully",HttpStatus.OK);
    }


    @GetMapping("username/{username}")
    public ResponseEntity<User> getUser(@PathVariable String username) {
        return new ResponseEntity( userService.getUser(username),HttpStatus.OK);
    }


    @GetMapping("users")
    public ResponseEntity<List<User>> getAllUsers() {
        return new ResponseEntity(userService.getAllUser(),HttpStatus.OK);
    }

}
