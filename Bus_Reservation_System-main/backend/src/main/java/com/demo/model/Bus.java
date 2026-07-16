package com.demo.model;

import java.time.LocalTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Entity
@Data
@Table(name = "bus")
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long busid;

    @NotBlank(message = "Bus name is required")
    private String busname;

    @NotBlank(message = "Driver name is required")
    private String drivername;

    @NotBlank(message = "Bus Type is required")
    private String bustype;

    @Column(nullable = true)
    private LocalTime bustime;

    @Column(nullable = true)
    private LocalTime departuretime;

    @Positive(message = "Number of seats are required")
    private Integer seats;

    @Positive(message = "Available seats is required")
    private Integer availableseats;

    @Positive(message = "Price is required")
    private double price;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "routeid", nullable = false)
    @JsonIgnoreProperties({"buses"})
    private Route route;

    // EXISTING
    @OneToMany(mappedBy = "bus", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference(value = "bus-reservation")
    private List<Reservation> reservations;

    // ✅ ADD THIS (VERY IMPORTANT FIX)
    @OneToMany(mappedBy = "bus", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("bus")
    private List<PassengerBooking> passengerBookings;

    // EXISTING
    @OneToMany(mappedBy = "bus", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference(value = "bus-feedback")
    private List<Feedback> feedbacks;
}
