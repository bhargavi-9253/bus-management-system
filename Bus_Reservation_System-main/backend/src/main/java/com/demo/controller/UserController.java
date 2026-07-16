
package com.demo.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.demo.model.User;
import com.demo.service.UserService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/user")
public class UserController {

    private UserService service;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    public UserController(UserService service) {
        this.service = service;
    }

    // 🔐 LOGIN (SECURE)
    

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginRequest) {

        User user = service.findByEmail(loginRequest.getEmail());

        if (user != null && passwordEncoder.matches(
                loginRequest.getPassword(),
                user.getPassword())) {

            return ResponseEntity.ok(
                Map.of(  "message", "Login Successful",
                        "email", user.getEmail(),
                        "userId", user.getUserid(),
                        "username", user.getUsername())
            );
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid Email or Password"));
        }
    }
    
    

    @PostMapping("/add")
    public ResponseEntity<User> addUser(@Valid @RequestBody User user) {
        User saved = service.adduser(user);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<User> updateUser(@PathVariable("id") Long userid,
                                           @Valid @RequestBody User user) {
        User updated = service.updateUser(userid, user);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/get/{id}")
    public User getUserById(@PathVariable("id") Long userid) {
        return service.getUserById(userid);
    }

    @GetMapping("/getAllUsers")
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    @DeleteMapping("/delete/{id}")
    public void deleteUser(@PathVariable("id") Long userid) {
        service.deleteUser(userid);
    }
}