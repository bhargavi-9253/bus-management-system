package com.demo.model;

import java.sql.Date;
import java.sql.Time;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.fasterxml.jackson.annotation.JsonBackReference;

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
@Table(name="feedback")
public class Feedback {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long feedbackid;
	
	private int driverrating;
	
	private int servicerating;
	
	private int overallrating;
	
	private String comments;
	
	private Date feedbackdate;
	
	private Time submitdate;
	
	@ManyToOne(optional = true)
	@JoinColumn(name = "busid", nullable = true)
	@JsonBackReference(value = "bus-feedback")
//	@OnDelete(action = OnDeleteAction.SET_NULL)
	private Bus bus;

	@ManyToOne(optional = true)
	@JoinColumn(name = "userid", nullable = true)
	@JsonBackReference(value = "user-feedback")
	private User user;

	@OneToOne(optional = true)
	@JoinColumn(name = "reservationid", unique = true, nullable = true)
	@JsonBackReference(value = "reservation-feedback")
	private Reservation reservation;



	
}
