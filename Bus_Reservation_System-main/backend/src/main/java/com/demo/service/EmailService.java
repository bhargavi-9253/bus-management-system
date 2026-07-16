package com.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendBookingEmail(String to, String name, String seat) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);
        message.setSubject("Bus Booking Confirmation");

        message.setText(
            "Hello " + name + ",\n\n" +
            "Your booking is CONFIRMED ✅\n\n" +
            "Seat Number: " + seat + "\n\n" +
            "Thank you for booking with us!"
        );

        mailSender.send(message);
    }
}