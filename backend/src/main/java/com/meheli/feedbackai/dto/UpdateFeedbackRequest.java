package com.meheli.feedbackai.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateFeedbackRequest {

    @NotBlank
    private String customerName;

    @Email
    private String email;
    
    @NotBlank
    private String feedbackText;
    
    @Min(1)
    @Max(5)
    private Integer rating;

   
}