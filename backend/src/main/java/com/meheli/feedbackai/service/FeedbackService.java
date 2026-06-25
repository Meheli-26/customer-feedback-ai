package com.meheli.feedbackai.service;

import com.meheli.feedbackai.dto.ApiResponse;
import com.meheli.feedbackai.dto.CreateFeedbackRequest;
import com.meheli.feedbackai.exception.ResourceNotFoundException;
import com.meheli.feedbackai.model.Feedback;
import com.meheli.feedbackai.repository.FeedbackRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    public FeedbackService(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    public ApiResponse<Feedback> createFeedback(CreateFeedbackRequest request) {

        Feedback feedback = new Feedback();

        feedback.setCustomerName(request.getCustomerName());
        feedback.setEmail(request.getEmail());
        feedback.setFeedbackText(request.getFeedbackText());
        feedback.setRating(request.getRating());
        feedback.setCreatedAt(Instant.now());
        Feedback savedFeedback = feedbackRepository.save(feedback);

        return new ApiResponse<>(
                true,
                "Feedback created successfully",
                savedFeedback
        );
    }

    public ApiResponse<Feedback> getFeedbackById(String id) {

        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Feedback ID cannot be null or empty");
        }

    Feedback feedback = feedbackRepository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Feedback not found with id : " + id));

    return new ApiResponse<>(
            true,
            "Feedback fetched successfully",
            feedback
    );
}
}