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
import com.demo.model.Bus;
import com.demo.service.BusService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/bus")
public class BusController {
	
	// inject service layer object by using constructor injection
		private BusService service;
		
		@Autowired
		public BusController(BusService service) {
			this.service = service;
		}
		
		//create a new Bus
		@PostMapping("/add")
		public ResponseEntity<?> addBus(@Valid @RequestBody Bus bus) {
		    System.out.println(bus);
		    return new ResponseEntity<>(service.addBus(bus), HttpStatus.CREATED);
		}

		
		//get all buses
		@GetMapping("/getAllBuses")
		public List<Bus> ListAllBuses(Model model){
			return service.getAllBuses();
		}
		
		//get bus by id
		@GetMapping("/get/{id}")
		public Bus getAdminById(@PathVariable("id") Long busid) {
			return service.getBusById(busid);
		}
		
		//update bus by id
		@PutMapping("/update/{id}")
		public ResponseEntity<Bus> updateBus(@PathVariable("id") Long busid, @Valid @RequestBody Bus bus){
			Bus updated = service.updateBus(busid, bus);
			return ResponseEntity.ok(updated);
		}
		
		@DeleteMapping("/delete/{id}")
		public void deleteBus(@PathVariable Long id) {
		    System.out.println("Deleting Bus ID: " + id);
		    service.deleteBus(id);
		}


}
