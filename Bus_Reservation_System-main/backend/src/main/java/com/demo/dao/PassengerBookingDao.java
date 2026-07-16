package com.demo.dao;


import org.springframework.data.jpa.repository.JpaRepository;
import com.demo.model.PassengerBooking;
import com.demo.model.Bus;

public interface PassengerBookingDao extends JpaRepository<PassengerBooking, Long> {

    boolean existsBySeatNumberAndBus(String seatNumber, Bus bus);
}