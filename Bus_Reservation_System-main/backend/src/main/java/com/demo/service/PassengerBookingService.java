package com.demo.service;


import java.util.List;

import com.demo.model.PassengerBooking;

public interface PassengerBookingService {
    PassengerBooking saveBooking(PassengerBooking booking);
    
    List<PassengerBooking> getAllBookings();
    
}