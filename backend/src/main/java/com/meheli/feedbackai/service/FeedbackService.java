package com.meheli.feedbackai.service;

import com.meheli.feedbackai.dto.ApiResponse;
import com.meheli.feedbackai.dto.CreateFeedbackRequest;
import com.meheli.feedbackai.dto.UpdateFeedbackRequest;
import com.meheli.feedbackai.exception.ResourceNotFoundException;
import com.meheli.feedbackai.model.Feedback;
import com.meheli.feedbackai.repository.FeedbackRepository;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.Instant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
@Validated
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    private static final Logger logger =
        LoggerFactory.getLogger(FeedbackService.class);

    public FeedbackService(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    public ApiResponse<Feedback> createFeedback(CreateFeedbackRequest request) {

        logger.info("Creating feedback for email {}", request.getEmail());

        Feedback feedback = new Feedback();

        feedback.setCustomerName(request.getCustomerName());
        feedback.setEmail(request.getEmail());
        feedback.setFeedbackText(request.getFeedbackText());
        feedback.setRating(request.getRating());
        feedback.setCreatedAt(Instant.now());
        Feedback savedFeedback = feedbackRepository.save(feedback);

        logger.info("Feedback saved successfully with id {}", savedFeedback.getId());

        return new ApiResponse<>(
                true,
                "Feedback created successfully",
                savedFeedback
        );
    }

        public ApiResponse<Feedback> getFeedbackById(String id) {

                logger.info("Fetching feedback with id {}", id);

                Feedback feedback = feedbackRepository.findByIdAndIsDeletedFalse(id)
                        .orElseThrow(() -> {
                logger.warn("Feedback not found with id {}", id);
                return new ResourceNotFoundException(
                        "Feedback not found with id : " + id);
                });

                logger.info("Successfully fetched feedback with id {}", id);

                return new ApiResponse<>(
                true,
                "Feedback fetched successfully",
                feedback
        );
}

    public ApiResponse<Feedback> updateFeedback(String id, UpdateFeedbackRequest request) {

        logger.info("Updating feedback with id {}", id);
        
        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Feedback not found with id : " + id));

        feedback.setCustomerName(request.getCustomerName());
        feedback.setEmail(request.getEmail());
        feedback.setFeedbackText(request.getFeedbackText());
        feedback.setRating(request.getRating());
        feedback.setUpdatedAt(Instant.now());

        Feedback updatedFeedback = feedbackRepository.save(feedback);

        logger.info("Feedback updated successfully with id {}", updatedFeedback.getId());

        return new ApiResponse<>(
                true,
                "Feedback updated successfully",
                updatedFeedback
        );
    }

    public ApiResponse<Void> deleteFeedbackById(String id) {

        logger.warn("Soft deleting feedback {}", id);

        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Feedback not found with id : " + id));

        feedback.setIsDeleted(true);
        feedback.setDeletedAt(Instant.now());
        feedbackRepository.save(feedback);

        logger.info("Feedback soft deleted with id {}", feedback.getId());

        return new ApiResponse<>(
                true,
                "Feedback deleted successfully",
                null
        );
    }
}