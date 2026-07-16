package com.demo.service;

import java.util.List;

import com.demo.model.Feedback;


public interface FeedbackService {
	
	Feedback addFeedback(Feedback feedback);
	
	Feedback updateFeedback(Long feedbackid, Feedback feedback);
	
	Feedback getFeedbackById(Long feedbackid);
	
	List<Feedback> getAlllFeedbacks();
	
	void deleteFeedback(Long feedbackid);
}
