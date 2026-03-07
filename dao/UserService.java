package org.example.ecommerce1.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import org.example.ecommerce1.Repository.UserRepo;
import org.example.ecommerce1.model.User;

@Service
public class UserService {

	@Autowired
	private UserRepo repo;

	@Autowired
	private PasswordEncoder encoder;

	public User saveUser(User user) {
		user.setPassword(encoder.encode(user.getPassword()));
		if (user.getRole() == null || user.getRole().isBlank()) {
			user.setRole("ROLE_USER");
		}
		return repo.save(user);
	}
}
