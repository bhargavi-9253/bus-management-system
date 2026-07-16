package com.demo.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Data
@Table(name="user")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long userid;
	
	@NotBlank(message="user name is required")
	private String username;
	
	@NotBlank(message="password is required")
	private String password;
	
	@NotBlank(message="first name is required")
	private String firstname;
	
	@NotBlank(message="last name is required")
	private String lastname;
	
	@NotNull(message = "contact number is required")
	@Min(value = 1000000000L, message = "contact number must be at least 10 digits")
	@Max(value = 9999999999L, message = "contact number must be at most 10 digits")
	private Long contact;
	
	@Column(unique = true)
	@Email(message="invalid email")
	private String email;
	
	@OneToMany(mappedBy = "user")
	@JsonManagedReference(value = "user-reservation")
	private List<Reservation> reservations;

	@OneToMany(mappedBy = "user")
	@JsonManagedReference(value = "user-feedback")
	private List<Feedback> feedbacks;


	
}
