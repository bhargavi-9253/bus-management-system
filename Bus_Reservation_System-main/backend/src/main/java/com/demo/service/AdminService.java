package com.demo.service;

import java.util.List;

import com.demo.model.Admin;

public interface AdminService {
	
	Admin addAdmin(Admin admin);
	
	Admin updateAdmin(Long adminid, Admin admin);
	
	Admin getAdminById(Long adminid);
	
	void deleteAdmin(Long adminid);
	
	List<Admin> getAllAdmins();
}
