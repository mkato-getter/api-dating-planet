package com.dating.planet.controller;

import com.dating.planet.entity.User;
import com.dating.planet.service.UserService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@ConditionalOnProperty(name = "spring.datasource.url", havingValue = "jdbc:h2:mem:testdb")
public class ApiController {

	@Autowired
	private UserService userService;

	@GetMapping("/health")
	public ResponseEntity<java.util.Map<String, Object>> health() {
		java.util.Map<String, Object> response = new java.util.HashMap<>();
		response.put("status", "UP");
		response.put("timestamp", java.time.LocalDateTime.now().toString());
		return ResponseEntity.ok(response);
	}

	@GetMapping("/users")
	public ResponseEntity<List<User>> getUsers() {
		List<User> users = userService.getAllUsers();
		return ResponseEntity.ok(users);
	}

	@GetMapping("/users/{id}")
	public ResponseEntity<User> getUserById(@PathVariable Long id) {
		User user = userService.getUserById(id);
		if (user != null) {
			return ResponseEntity.ok(user);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@PostMapping("/users")
	public ResponseEntity<User> createUser(@RequestBody User user) {
		User savedUser = userService.createUser(user);
		return ResponseEntity.ok(savedUser);
	}
}