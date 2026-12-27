package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.examly.springapp.model.Feedback;
import com.examly.springapp.service.FeedbackService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    private static final Logger logger = LoggerFactory.getLogger(FeedbackController.class);
    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> createFeedback(@Valid @RequestBody Feedback feedback) {

        logger.info("Received request to create feedback for user ID: {}", feedback.getUser().getUserId());
        Feedback created = feedbackService.createFeedback(feedback);

        logger.info("Feedback created with ID: {}", created.getFeedbackId());
        return ResponseEntity.status(201).body(created);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getAllFeedback() {

        logger.info("Fetching all feedbacks");
        List<Feedback> feedbacks = feedbackService.getAllFeedback();

        logger.info("Total feedbacks found: {}", feedbacks.size());
        return ResponseEntity.status(200).body(feedbacks);
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getFeedbackByUser(@PathVariable long userId) {

        logger.info("Fetching feedbacks for user ID: {}", userId);
        List<Feedback> feedbacks = feedbackService.getFeedbackByUserId(userId);

        logger.info("Feedbacks found for user ID {}: {}", userId, feedbacks.size());
        return ResponseEntity.status(200).body(feedbacks);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Feedback> deleteFeedback(@PathVariable("id") long feedbackId) {

        logger.info("Deleting feedback with ID: {}", feedbackId);
        Feedback deletedFeedback = feedbackService.deleteFeedback(feedbackId);

        logger.info("Deleted feedback with ID: {}", feedbackId);
        return ResponseEntity.status(204).body(deletedFeedback);
    }

    @GetMapping("/{feedbackId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getFeedbackById(@PathVariable long feedbackId) {

        logger.info("Fetching feedback with ID: {}", feedbackId);
        Feedback feedback = feedbackService.getFeedbackById(feedbackId);

        logger.info("Found feedback with ID: {}", feedbackId);
        return ResponseEntity.status(200).body(feedback);
    }
}
