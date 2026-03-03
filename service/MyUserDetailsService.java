package org.example.ecommerce1.service;

import org.example.ecommerce1.Repository.UserRepo;
import org.example.ecommerce1.model.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.*;

@Service
public class MyUserDetailsService implements UserDetailsService {

	@Autowired
	private UserRepo repo;

	@Override
	public UserDetails loadUserByUsername(String username)
			throws UsernameNotFoundException {

		System.out.println("LOADING USER: " + username);

		return repo.findByUsername(username)
				.map(UserPrincipal::new)
				.orElseThrow(() ->
						new UsernameNotFoundException("User not found"));
	}
}
