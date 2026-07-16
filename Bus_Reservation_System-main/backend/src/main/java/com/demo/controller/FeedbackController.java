package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.Feedback;
import com.demo.service.FeedbackService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/feedbacks")
public class FeedbackController {
	
	private FeedbackService service;
	
	@Autowired
	public FeedbackController(FeedbackService service) {
		this.service = service;
	}
	
	//create a new feedback
		@PostMapping("/add")
		public ResponseEntity<Feedback> addFeedback(@Valid @RequestBody Feedback feedback){
			Feedback saved = service.addFeedback(feedback);
			return new ResponseEntity(saved, HttpStatus.CREATED);
		}
		
		//get all feedbacks
		@GetMapping("/getAllFeedbacks")
		public List<Feedback> getAllFeedbacks(Model model){
			return service.getAlllFeedbacks();
		}
		
		//get feedback by id
		@GetMapping("/get/{id}")
		public Feedback getFeedbackById(@PathVariable("id") Long feedbackid) {
			return service.getFeedbackById(feedbackid);
		}
		
		//update admin by id
		@PutMapping("/update/{id}")
		public ResponseEntity<Feedback> updateFeedback(@PathVariable("id") Long feedbackid, @Valid @RequestBody Feedback feedback){
			Feedback updated = service.updateFeedback(feedbackid, feedback);
			return ResponseEntity.ok(updated);
		}
		
		@DeleteMapping("/delete/{id}")
		public ResponseEntity<?> deleteFeedback(@PathVariable("id") Long feedbackid) {
			service.deleteFeedback(feedbackid);
			return ResponseEntity.ok("Deleted successfully");
		}
		
}
