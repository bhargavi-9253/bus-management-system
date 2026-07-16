package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.AdminDao;
import com.demo.exceptions.ResourceNotFoundException;
import com.demo.model.Admin;

@Service
public class AdminServiceImpl implements AdminService{
	
	private AdminDao dao;
	
	@Autowired
	public AdminServiceImpl(AdminDao admindao) {
		this.dao = admindao;
	}

	@Override
	public Admin addAdmin(Admin admin) {
		return dao.save(admin);
	}

	@Override
	public Admin updateAdmin(Long adminid, Admin admin) {
		Admin adminexist = dao.findById(adminid).orElseThrow(
				() -> new ResourceNotFoundException("Admin Not Found"+ adminid)
				);
		adminexist.setUsername(admin.getUsername());
		adminexist.setPassword(admin.getPassword());
		
		return dao.save(adminexist);
	}

	@Override
	public Admin getAdminById(Long adminid) {
		return dao.findById(adminid).get();
	}

	@Override
	public void deleteAdmin(Long adminid) {
		dao.deleteById(adminid);
		System.out.println("admin deleted"+ adminid);
		
	}

	@Override
	public List<Admin> getAllAdmins() {
		return dao.findAll();
	}

}
