package org.example.ecommerce1.controller;

import org.example.ecommerce1.dao.UserService;
import org.example.ecommerce1.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class UserController {

	@Autowired
	private UserService service;

	@PostMapping("register")
	public ResponseEntity<Map<String, Object>> register(@RequestBody User user) {
		User savedUser = service.saveUser(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
				"id", savedUser.getId(),
				"username", savedUser.getUsername(),
				"role", savedUser.getRole()
		));
	}
}
