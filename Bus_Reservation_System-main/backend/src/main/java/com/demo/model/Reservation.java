package com.demo.model;

import java.sql.Date;
import java.sql.Time;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="reservation")
public class Reservation {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long reservationid;
	
	private String reservationstatus;
	
	private String reservationtype;
	
	private Date reservationdate;
	
	private Time reservaiontime;
	
	private String source;
	
	private String destination;
	
	private int seatsrequired;
	
	private Time journeystarted;
	
	private Time journeyended;
	
	@ManyToOne
	@JoinColumn(name = "busid")
	@JsonBackReference(value = "bus-reservation")
//	@OnDelete(action = OnDeleteAction.SET_NULL)
	private Bus bus;

	@ManyToOne
	@JoinColumn(name = "userid", nullable = false)
	@JsonBackReference(value = "user-reservation")
	private User user;

	@OneToOne(mappedBy = "reservation", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference(value = "reservation-feedback")
	private Feedback feedback;



}
