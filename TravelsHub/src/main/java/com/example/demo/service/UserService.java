package com.example.demo.service;

import java.util.List;

import com.example.demo.Dto.LoginDto;
import com.example.demo.Dto.SignUpDto;
import com.example.demo.entity.User;

public interface UserService {
	
	
	
	public User RegisterUser(SignUpDto signupdto);
	public String loginUser(LoginDto logindto);
	public User getUser(String username);
	public List<User>getAllUser();
	
	

}
