package com.meheli.feedbackai.controller;

import com.meheli.feedbackai.dto.ApiResponse;
import com.meheli.feedbackai.dto.CreateFeedbackRequest;
import com.meheli.feedbackai.dto.UpdateFeedbackRequest;
import com.meheli.feedbackai.model.Feedback;
import com.meheli.feedbackai.service.FeedbackService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/feedback")
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @PostMapping
    public ApiResponse<Feedback> createFeedback(
            @Valid @RequestBody CreateFeedbackRequest request) {

        return feedbackService.createFeedback(request);
    }

    @GetMapping("/{id}")
    public ApiResponse<Feedback> getFeedbackById(@PathVariable @NotBlank @NotNull @NotEmpty String id) {

    return feedbackService.getFeedbackById(id);
    
    }

    @PutMapping("/{id}")
    public ApiResponse<Feedback> updateFeedback(@PathVariable @NotBlank @NotNull @NotEmpty String id, @Valid @RequestBody UpdateFeedbackRequest request) {

        return feedbackService.updateFeedback(id, request);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteFeedbackById(@PathVariable @NotBlank @NotNull @NotEmpty String id) {

        return feedbackService.deleteFeedbackById(id);
    }
}