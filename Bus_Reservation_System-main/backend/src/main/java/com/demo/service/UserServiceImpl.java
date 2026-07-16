package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.demo.dao.UserDao;
import com.demo.exceptions.ResourceNotFoundException;
import com.demo.model.User;

@Service
public class UserServiceImpl implements UserService {

    private UserDao dao;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImpl(UserDao userdao) {
        this.dao = userdao;
    }

    @Override
    public User adduser(User user) {
        // 🔐 Encrypt password
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return dao.save(user);
    }

    @Override
    public User findByEmail(String email) {
        return dao.findByEmail(email);
    }

    @Override
    public User updateUser(Long userid, User user) {
        User exist = dao.findById(userid).orElseThrow(
                () -> new ResourceNotFoundException("User not found " + userid)
        );

        exist.setUsername(user.getUsername());

        // 🔐 Encode only if password updated
        if (user.getPassword() != null) {
            exist.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        exist.setFirstname(user.getFirstname());
        exist.setLastname(user.getLastname());

        // ✅ FIXED BUG
        exist.setEmail(user.getEmail());

        exist.setContact(user.getContact());
        exist.setFeedbacks(user.getFeedbacks());
        exist.setReservations(user.getReservations());

        return dao.save(exist);
    }

    @Override
    public User getUserById(Long userid) {
        return dao.findById(userid).orElseThrow(
                () -> new ResourceNotFoundException("User not found " + userid)
        );
    }

    @Override
    public void deleteUser(Long userid) {
        dao.deleteById(userid);
    }

    @Override
    public List<User> getAllUsers() {
        return dao.findAll();
    }
}



