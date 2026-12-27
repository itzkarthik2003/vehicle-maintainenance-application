package com.examly.springapp.mapper;

import com.examly.springapp.dto.LoginDTO;
import com.examly.springapp.model.User;

public class LoginMapper {

	public LoginDTO createLoginDTO(User user, String token) {

		return new LoginDTO(token, user.getUsername(),user.getPassword(), user.getUserId(), user.getUserRole());
	}
}