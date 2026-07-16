package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.demo.model.PassengerBooking;
import com.demo.service.PassengerBookingService;
import com.demo.dao.PassengerBookingDao;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/booking")
public class PassengerBookingController {

    @Autowired
    private PassengerBookingService service;

    @Autowired
    private PassengerBookingDao bookingDao;

    // ✅ ADD BOOKING
    @PostMapping("/add")
    public PassengerBooking addBooking(@RequestBody PassengerBooking booking) {
        return service.saveBooking(booking);
    }

    // ✅ GET ALL BOOKINGS
    @GetMapping("/all")
    public List<PassengerBooking> getAllBookings() {
        return service.getAllBookings();
    }

    // ✅ DELETE BOOKING (FIXED POSITION)
    @DeleteMapping("/delete/{id}")
    public String deleteBooking(@PathVariable Long id) {
        bookingDao.deleteById(id);
        return "Deleted successfully";
    }
}