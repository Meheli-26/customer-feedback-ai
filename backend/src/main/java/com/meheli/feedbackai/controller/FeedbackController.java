package com.meheli.feedbackai.controller;

import com.meheli.feedbackai.dto.ApiResponse;
import com.meheli.feedbackai.dto.CreateFeedbackRequest;
import com.meheli.feedbackai.model.Feedback;
import com.meheli.feedbackai.service.FeedbackService;
import jakarta.validation.Valid;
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
    public ApiResponse<Feedback> getFeedbackById(@PathVariable String id) {

    return feedbackService.getFeedbackById(id);
    
    }
}