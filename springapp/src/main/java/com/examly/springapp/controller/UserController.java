package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.config.JwtUtils;
import com.examly.springapp.dto.LoginDTO;
import com.examly.springapp.exceptions.ErrorResponse;
import com.examly.springapp.exceptions.UserNotFoundException;
import com.examly.springapp.mapper.LoginMapper;
import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class UserController {

	private static Logger logger = LoggerFactory.getLogger(UserController.class);
	private AuthenticationManager authenticationManager;
	private LoginMapper loginMapper = new LoginMapper();
	private final UserService userService;
	private JwtUtils jwtUtils;

	public UserController(UserService userService, AuthenticationManager authenticationManager, JwtUtils jwtUtils) {

		this.userService = userService;
		this.authenticationManager = authenticationManager;
		this.jwtUtils = jwtUtils;
	}

	@PostMapping("/register")
	public ResponseEntity<?> createUser(@Valid @RequestBody User user) {
		logger.info("Received request to create new user with user ID: {}", user.getUserId());
		user = userService.createUser(user);

		if (user != null) {
			logger.info("Creates a new user account with ID: {}", user.getUserId());
			return ResponseEntity.status(201).body(user);
		} else {
			return ResponseEntity.status(400).body(new ErrorResponse("User not added."));
		}
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO) {

		logger.info("Received request for logging in");

		try {
			logger.info("User {} logged in successfully.", loginDTO.getUsername());

			User existingUser = userService.getUserByName(loginDTO.getUsername())
					.orElseThrow(() -> new UserNotFoundException("User not found."));
			
			if (!existingUser.isActive()) {
				throw new UserNotFoundException("User is deactivated.");
			}

			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(loginDTO.getUsername(), loginDTO.getPassword()));

			SecurityContextHolder.getContext().setAuthentication(authentication);

			String jwtToken = jwtUtils.createToken(authentication);

			loginDTO = loginMapper.createLoginDTO(existingUser, jwtToken);
			return ResponseEntity.status(200).body(loginDTO);
		} catch (Exception e) {

			logger.info("Login failed, Invalid login credentials for user {} ", loginDTO.getUsername());
			return ResponseEntity.status(401).body(new ErrorResponse(e.getMessage()));
		}
	}

	@GetMapping("/user")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<?> findAllUsers() {

		logger.info("Received request for fetching all users");
		List<User> users = userService.findAllUsers();

		if (users.isEmpty()) {
			logger.info("No users found");
			return ResponseEntity.status(404).body(new ErrorResponse("No users found."));
		} else {
			logger.info("Fetching all users");
			return ResponseEntity.status(200).body(users);
		}
	}

	@GetMapping("/user/{userId}")
	@PreAuthorize("hasRole('USER')")
	public ResponseEntity<?> getByUserId(@PathVariable long userId) {

		User user = userService.getByUserId(userId);

		if (user != null) {
			logger.info("Fetched user details for User ID: {}", userId);
			return ResponseEntity.status(200).body(user);
		} else {
			logger.info("No details found for the user ID: {}", userId);
			return ResponseEntity.status(404).body(new ErrorResponse("No user found."));
		}
	}

	@PutMapping("/user/view/profile")
	@PreAuthorize("hasRole('USER')")
	public ResponseEntity<?> updateUser(@RequestBody User user) {

		logger.info("Updating the user details");
		long userId = user.getUserId(); 
		user = userService.updateUser(user);

		if (user != null) {
			logger.info("User details updated successfully for user ID: {}", userId);
			return ResponseEntity.status(200).body(user);
		} else {
			logger.info("User details not updated for user ID: {}", userId);
			return ResponseEntity.status(404).body(new ErrorResponse("User not found."));
		}
	}

	@DeleteMapping("/user/deactivate/{id}")
	@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
	public ResponseEntity<?> deactivateUser(@PathVariable long id) {

		logger.info("Received request for deactivating the user");
		User user = userService.getByUserId(id);

		if (user == null) {
			logger.info("User not found for deactivation");
			return ResponseEntity.status(404).body(new ErrorResponse("User not found."));
		}

		boolean result = userService.deactivateUser(id);

		if (result) {
			logger.info("User with user ID: {} deactivated successfully", id);
			return ResponseEntity.status(204).body(user);
		} else {
			return ResponseEntity.status(403).body(new ErrorResponse("User not deactivated."));
		}
	}

	@GetMapping("/name/{name}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<?> getUserByName(@PathVariable String name) {

		logger.info("Fetching user details for user name: {}", name);
		Optional<User> user = userService.getUserByName(name);

		if (user.isPresent()) {
			logger.info("Fetched user details for user name: {}", name);
			return ResponseEntity.status(200).body(user);
		} else {
			logger.info("No user found for user name: {}", name);
			return ResponseEntity.status(404).body(new ErrorResponse("User not found."));
		}
	}

	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<?> deleteUser(@PathVariable long id) {

		logger.info("Received request for deleting the user");
		User user = userService.getByUserId(id);

		if (user == null) {
			logger.info("User not found for deletion");
			return ResponseEntity.status(404).body(new ErrorResponse("User not found."));
		}

		boolean result = userService.deleteUser(id);

		if (result) {
			logger.info("User with user ID: {} deleted successfully", id);
			return ResponseEntity.status(204).body(user);
		} else {
			return ResponseEntity.status(403).body(new ErrorResponse("User not deleted."));
		}
	}
}