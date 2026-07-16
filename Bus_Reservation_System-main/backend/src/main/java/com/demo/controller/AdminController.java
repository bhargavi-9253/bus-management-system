package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.Admin;
import com.demo.service.AdminService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/admin")        //class level url
public class AdminController {
	
	// inject service layer object by using constructor injection
	private AdminService service;
	
	@Autowired
	public AdminController(AdminService service) {
		this.service = service;
	}
	
	//create a new admin
	@PostMapping("/add")
	public ResponseEntity<Admin> addAdmin(@Valid @RequestBody Admin admin){
		Admin saved = service.addAdmin(admin);
		return new ResponseEntity(saved, HttpStatus.CREATED);
	}
	
	//get all admins
	@GetMapping("/getAllAdmins")
	public List<Admin> ListAllAdmins(Model model){
		return service.getAllAdmins();
	}
	
	//get admin by id
	@GetMapping("/getAdmin/{id}")
	public Admin getAdminById(@PathVariable("id") Long adminid) {
		return service.getAdminById(adminid);
	}
	
	//update admin by id
	@PutMapping("/update/{id}")
	public ResponseEntity<Admin> updateAdmin(@PathVariable("id") Long adminid, @Valid @RequestBody Admin admin){
		Admin updated = service.updateAdmin(adminid, admin);
		return ResponseEntity.ok(updated);
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteAdmin(@PathVariable("id") Long adminid) {
		service.deleteAdmin(adminid);
	}
	
}
