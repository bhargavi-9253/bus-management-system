package com.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.demo.dao.BusDao;
import com.demo.dao.FeedbackDao;
import com.demo.dao.ReservationDao;
import com.demo.dao.UserDao;
import com.demo.exceptions.ResourceNotFoundException;
import com.demo.model.Feedback;
import com.demo.model.Reservation;

@Service
public class FeedbackServiceImpl implements FeedbackService{
	
	private final FeedbackDao feedbackDao;
    private final BusDao busDao;
    private final UserDao userDao;
    private final ReservationDao reservationDao;
	
	
    public FeedbackServiceImpl(
            FeedbackDao feedbackDao,
            BusDao busDao,
            UserDao userDao,
            ReservationDao reservationDao) {
        this.feedbackDao = feedbackDao;
        this.busDao = busDao;
        this.userDao = userDao;
        this.reservationDao = reservationDao;
    }

    @Override
    public Feedback addFeedback(Feedback feedback) {

        Long busId = feedback.getBus().getBusid();
        Long userId = feedback.getUser().getUserid();
        Long reservationId = feedback.getReservation().getReservationid();

        var bus = busDao.findById(busId)
                .orElseThrow(() -> new ResourceNotFoundException("Bus not found " + busId));

        var user = userDao.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found " + userId));

        var reservation = reservationDao.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found " + reservationId));

        feedback.setBus(bus);
        feedback.setUser(user);
        feedback.setReservation(reservation);

        return feedbackDao.save(feedback);
    }

	@Override
	public Feedback updateFeedback(Long feedbackid, Feedback feedback) {
		Feedback exist = feedbackDao.findById(feedbackid).orElseThrow(
				() -> new ResourceNotFoundException("Feedback not found "+feedbackid)
				);
		exist.setFeedbackdate(feedback.getFeedbackdate());
		exist.setComments(feedback.getComments());
		exist.setDriverrating(feedback.getDriverrating());
		exist.setOverallrating(feedback.getOverallrating());
		exist.setServicerating(feedback.getServicerating());
		exist.setSubmitdate(feedback.getSubmitdate());
		
		return feedbackDao.save(exist);
	}

	@Override
	public Feedback getFeedbackById(Long feedbackid) {
		return feedbackDao.findById(feedbackid).get();
	}


	@Override
	public void deleteFeedback(Long id) {
	    Feedback feedback = feedbackDao.findById(id).orElseThrow();

	    if (feedback.getReservation() != null) {
	        Reservation r = feedback.getReservation();
	        r.setFeedback(null);
	        reservationDao.save(r);
	    }

	    feedbackDao.delete(feedback);
	}

	@Override
	public List<Feedback> getAlllFeedbacks() {
		return feedbackDao.findAll();
	}

}
