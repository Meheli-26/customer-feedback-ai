package com.meheli.feedbackai.repository;

import com.meheli.feedbackai.model.Feedback;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FeedbackRepository extends MongoRepository<Feedback, String> {
}