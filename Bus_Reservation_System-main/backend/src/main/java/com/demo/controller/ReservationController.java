package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.Reservation;
import com.demo.service.ReservationService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
	
	private ReservationService service;
	
	@Autowired
	public ReservationController(ReservationService service) {
		this.service = service;
	}
	
	//create a new reservation
		@PostMapping("/add")
		public ResponseEntity<Reservation> addReservation(@Valid @RequestBody Reservation reservation){
			Reservation saved = service.addReservation(reservation);
			return new ResponseEntity(saved, HttpStatus.CREATED);
		}
	
	//get all reservations
		@GetMapping("/getAllReservations")
		public List<Reservation> ListAllReservations(Model model){
			return service.getAllReservations();
		}
		
		//get admin by id
		@GetMapping("/get/{id}")
		public Reservation getReservationById(@PathVariable("id") Long reservationid) {
			return service.getReservationById(reservationid);
		}
}
