package com.demo.service;

import java.util.List;

import com.demo.model.Admin;
import com.demo.model.User;


public interface UserService {
	
	User adduser(User user);
	
//	User findByEmailAndPassword(String email, String password);
	
	 User findByEmail(String email);

	
	User updateUser(Long userid, User user);
	
	User getUserById(Long userid);
	
	void deleteUser(Long userid);
	
	List<User> getAllUsers();
}
