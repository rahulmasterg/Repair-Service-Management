package repairsiteproject.rahul.repairsite.service;

import repairsiteproject.rahul.repairsite.model.Feedback;

import java.util.List;

public interface FeedbackService {

    Feedback createFeedback(Feedback feedback);

    List<Feedback> getAllFeedbacks();

    Feedback getFeedbackById(Long id);

    void deleteFeedback(Long id);
}