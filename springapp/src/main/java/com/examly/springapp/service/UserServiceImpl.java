package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.examly.springapp.config.UserPrinciple;
import com.examly.springapp.exceptions.UserNotFoundException;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

@Service
public class UserServiceImpl implements UserDetailsService, UserService {

	private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);
	private final PasswordEncoder encoder;
	private final UserRepo userRepo;

	public UserServiceImpl(UserRepo userRepo, PasswordEncoder encoder) {
		this.userRepo = userRepo;
		this.encoder = encoder;
	}

	@Override
	public User createUser(User user) {

		logger.info("Creating user with username: {}", user.getUsername());
		user.setPassword(encoder.encode(user.getPassword()));

		User savedUser = userRepo.save(user);
		logger.info("User created successfully: ID = {}", savedUser.getUserId());
		return savedUser;
	}

	@Override
	public List<User> findAllUsers() {

		logger.info("Fetching all users from database");
		List<User> users = userRepo.findAll();

		if (users.isEmpty()) {
			logger.warn("No users found in the system");
			throw new UserNotFoundException("No users found in the system");
		}

		logger.info("Found {} users", users.size());
		return users;
	}

	@Override
	public boolean deleteUser(long userId) {

		logger.info("Attempting to delete user with ID: {}", userId);

		if (userRepo.existsById(userId)) {
			userRepo.deleteById(userId);
			logger.info("User with ID {} deleted successfully", userId);
			return true;
		} else {
			logger.warn("User with ID {} not found", userId);
			throw new UserNotFoundException("User not found");
		}
	}

	@Override
	public Optional<User> getUserByName(String name) {

		logger.info("Searching for user with name: {}", name);
		Optional<User> user = Optional.ofNullable(userRepo.getUserByName(name));

		if (user.isPresent()) {
			logger.info("User found: {}", user.get().getUserId());
			return user;
		} else {
			logger.warn("User with name '{}' not found", name);
			throw new UserNotFoundException("User not found");
		}
	}

	@Override
	public User getByUserId(long userId) {

		logger.info("Fetching user with ID: {}", userId);
		User user = userRepo.findById(userId).orElse(null);

		if (user == null) {
			logger.warn("User with ID {} not found", userId);
			throw new UserNotFoundException("User not found");
		} else {
			logger.info("User retrieved successfully: {}", user.getUsername());
			return user;
		}
	}

	@Override
	public User updateUser(User user) {

		logger.info("Updating user with ID: {}", user.getUserId());
		User existingUser = userRepo.findById(user.getUserId()).orElse(null);

		if (existingUser != null) {
			User updatedUser = userRepo.save(user);
			logger.info("User updated successfully: {}", updatedUser.getUsername());
			return updatedUser;
		} else {
			logger.warn("User with ID {} not found for update", user.getUserId());
			throw new UserNotFoundException("User not found");
		}
	}

	@Override
	public UserDetails loadUserByUsername(String username) {

		logger.info("Loading user details by username: {}", username);
		User user = userRepo.getUserByName(username);

		if (user == null) {
			logger.warn("User '{}' not found during authentication", username);
			throw new UserNotFoundException("User not found");
		} else {
			logger.info("User '{}' loaded for authentication", username);
			return UserPrinciple.build(user);
		}
	}

	@Override
	public boolean deactivateUser(long userId) {

		logger.info("Attempting to deactivate user with ID: {}", userId);
		User user = userRepo.findById(userId).orElse(null);

		if (user != null) {
			user.setActive(false);
			userRepo.save(user);
			logger.info("User with ID {} deactivated successfully", userId);
			return true;
		} else {
			logger.warn("User with ID {} not found", userId);
			throw new UserNotFoundException("User not found");
		}
	}
}