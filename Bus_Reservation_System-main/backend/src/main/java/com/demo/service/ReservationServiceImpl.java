package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.ReservationDao;
import com.demo.exceptions.ResourceNotFoundException;
import com.demo.model.Reservation;

@Service
public class ReservationServiceImpl implements ReservationService{
	
	private ReservationDao dao;
	
	@Autowired
	public ReservationServiceImpl(ReservationDao reservationDao) {
		this.dao = reservationDao;
	}
	
	@Override
	public Reservation addReservation(Reservation reservation) {
		return dao.save(reservation);
	}

	@Override
	public Reservation updateReservation(Long reservationid, Reservation reservation) {
		Reservation exist = dao.findById(reservationid).orElseThrow(
				()-> new ResourceNotFoundException("Reservation not found "+reservationid)
				);
		exist.setSeatsrequired(reservation.getSeatsrequired());
		exist.setDestination(reservation.getDestination());
		exist.setReservationtype(reservation.getReservationtype());
		exist.setReservationstatus(reservation.getReservationstatus());
		exist.setJourneystarted(reservation.getJourneystarted());
		exist.setJourneyended(reservation.getJourneyended());
		exist.setSeatsrequired(reservation.getSeatsrequired());
		exist.setReservationdate(reservation.getReservationdate());
		exist.setSource(reservation.getSource());
		exist.setUser(reservation.getUser());
		exist.setBus(reservation.getBus());
		exist.setFeedback(reservation.getFeedback());
		
		return dao.save(exist);
	}

	@Override
	public Reservation getReservationById(Long reservationid) {
		return dao.findById(reservationid).get();
	}

	@Override
	public List<Reservation> getAllReservations() {
		return dao.findAll();
	}

	@Override
	public void deleteReservation(Long reservationid) {
		dao.deleteById(reservationid);
		
	}

}
