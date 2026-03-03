package org.example.ecommerce1.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Table(name = "users")
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "users_seq")
	@SequenceGenerator(name = "users_seq", sequenceName = "users_id_seq", allocationSize = 1)
	private Long id;

	@Column(unique = true)
	private String username;

	private String password;

	private String role; // ROLE_USER, ROLE_ADMIN

}
