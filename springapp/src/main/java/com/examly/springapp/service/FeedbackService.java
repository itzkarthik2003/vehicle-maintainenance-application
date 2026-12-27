package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Feedback;

public interface FeedbackService {

    Feedback createFeedback(Feedback feedback); // to create feedback

    List<Feedback> getAllFeedback();

    List<Feedback> getFeedbackByUserId(long userId); // to get feedbacks posted by the user

    Feedback deleteFeedback(long feedbackId);

    Feedback getFeedbackById(long feedbackId);
}