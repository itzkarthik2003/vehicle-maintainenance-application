package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;

import com.examly.springapp.model.User;

public interface UserService {

	User createUser(User user);

	List<User> findAllUsers();

	User getByUserId(long userId);

	boolean deleteUser(long id);

	Optional<User> getUserByName(String name);

	User updateUser(User user);

	UserDetails loadUserByUsername(String username);

    boolean deactivateUser(long id);
}
