package com.meheli.feedbackai.repository;

import com.meheli.feedbackai.model.Feedback;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface FeedbackRepository extends MongoRepository<Feedback, String> {

    List<Feedback> findByIsDeletedFalse();

    Optional<Feedback> findByIdAndIsDeletedFalse(String id);
}