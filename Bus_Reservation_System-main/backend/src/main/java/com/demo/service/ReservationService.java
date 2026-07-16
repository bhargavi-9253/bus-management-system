package com.demo.service;

import java.util.List;

import com.demo.model.Reservation;


public interface ReservationService {
	
	Reservation addReservation(Reservation reservation);
	
	Reservation updateReservation(Long reservationid, Reservation reservation);
	
	List<Reservation> getAllReservations();
	
	void deleteReservation(Long reservationid);

	Reservation getReservationById(Long reservationid);
}
