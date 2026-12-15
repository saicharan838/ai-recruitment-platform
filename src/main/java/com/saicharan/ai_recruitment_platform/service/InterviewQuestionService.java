package com.saicharan.ai_recruitment_platform.service;

import com.saicharan.ai_recruitment_platform.dto.InterviewQuestionRequest;
import com.saicharan.ai_recruitment_platform.dto.InterviewQuestionResponse;

import java.util.List;

public interface InterviewQuestionService {

    InterviewQuestionResponse createQuestion(InterviewQuestionRequest request);

    List<InterviewQuestionResponse> getAllQuestions();

    InterviewQuestionResponse getQuestionById(Long id);

    InterviewQuestionResponse updateQuestion(Long id, InterviewQuestionRequest request);

    void deleteQuestion(Long id);
}