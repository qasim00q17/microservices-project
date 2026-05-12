package com.example.feedback_service.service;

import com.example.feedback_service.model.Feedback;
import com.example.feedback_service.repository.FeedbackRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    @Transactional(readOnly = true)
    public List<Feedback> getAllFeedbacks() {
        return feedbackRepository.findAll();
    }

    @Transactional
    public Feedback createFeedback(Feedback feedback) {
        Feedback saved = feedbackRepository.save(feedback);
        log.debug("New feedback created, id: {}", saved.getId());
        return saved;
    }
}