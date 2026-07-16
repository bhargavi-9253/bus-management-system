package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.PassengerBookingDao;
import com.demo.dao.BusDao;
import com.demo.model.Bus;
import com.demo.model.PassengerBooking;

@Service
public class PassengerBookingServiceImpl implements PassengerBookingService {

    @Autowired
    private PassengerBookingDao bookingDao;

    @Autowired
    private BusDao busDao;

    @Autowired
    private EmailService emailService;

    @Override
    public PassengerBooking saveBooking(PassengerBooking booking) {

        // ✅ Get bus
        Bus bus = busDao.findById(
                booking.getBus().getBusid()
        ).orElseThrow(() -> new RuntimeException("Bus not found"));

        // ✅ Check seats
        if (bus.getAvailableseats() <= 0) {
            throw new RuntimeException("No seats available");
        }

        // ✅ Reduce seat count
        bus.setAvailableseats(bus.getAvailableseats() - 1);

        // ✅ Set bus to booking
        booking.setBus(bus);

        // ✅ Save booking
        PassengerBooking saved = bookingDao.save(booking);

        // ✅ SEND EMAIL AFTER BOOKING
        try {
            emailService.sendBookingEmail(
                saved.getEmail(),
                saved.getName(),
                saved.getSeatNumber()
            );
        } catch (Exception e) {
            System.out.println("Email sending failed: " + e.getMessage());
        }

        return saved;
    }

    @Override
    public List<PassengerBooking> getAllBookings() {
        return bookingDao.findAll();
    }
}