package com.examly.springapp.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;

import com.examly.springapp.exceptions.BadRequestException;
import com.examly.springapp.exceptions.ConflictException;
import com.examly.springapp.exceptions.ResourceNotFoundException;
import com.examly.springapp.model.Feedback;
import com.examly.springapp.repository.FeedbackRepo;

@Service

public class FeedbackServiceImpl implements FeedbackService {

    private static final Logger logger = LoggerFactory.getLogger(FeedbackServiceImpl.class);
    private final FeedbackRepo feedbackRepo;

    public FeedbackServiceImpl(FeedbackRepo feedbackRepo) {
        this.feedbackRepo = feedbackRepo;
    }

    @Override
    public Feedback createFeedback(Feedback feedback) {

        logger.info("Creating feedback for user ID: {}", feedback.getUser().getUserId());
        
        if (feedback.getMessage() == null || feedback.getRating() <= 0) {
            logger.error("Invalid feedback data: {}", feedback);
            throw new ConflictException("Invalid feedback data.");
        }

        Feedback saved = feedbackRepo.save(feedback);
        logger.info("Feedback saved with ID: {}", saved.getFeedbackId());
        return saved;
    }

    @Override
    public List<Feedback> getAllFeedback() {

        logger.info("Retrieving all feedbacks");
        List<Feedback> feedbacks = feedbackRepo.findAll();

        if (feedbacks.isEmpty()) {
            logger.error("No feedbacks found");
            throw new BadRequestException("No feedbacks found.");
        }
        
        return feedbacks;
    }

    @Override
    public List<Feedback> getFeedbackByUserId(long userId) {

        logger.info("Retrieving feedbacks for user ID: {}", userId);
        List<Feedback> feedbacks = feedbackRepo.findFeedbackByUserId(userId);

        if (feedbacks.isEmpty()) {
            logger.error("No feedbacks found for user ID: {}", userId);
            throw new ResourceNotFoundException("No feedbacks found for user ID: " + userId);
        }

        return feedbacks;
    }

    @Override
    public Feedback deleteFeedback(long feedbackId) {

        logger.info("Attempting to delete feedback with ID: {}", feedbackId);
        Feedback feedback = feedbackRepo.findById(feedbackId)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback not found"));

        feedbackRepo.delete(feedback);
        logger.info("Feedback deleted with ID: {}", feedbackId);

        return feedback;
    }

    @Override
    public Feedback getFeedbackById(long feedbackId) {

        logger.info("Retrieving feedback with ID: {}", feedbackId);
        return feedbackRepo.findById(feedbackId)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback not found with ID: " + feedbackId));
    }
}
