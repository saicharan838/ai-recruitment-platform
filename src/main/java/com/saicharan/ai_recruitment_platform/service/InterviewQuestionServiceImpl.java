package com.saicharan.ai_recruitment_platform.service.impl;

import com.saicharan.ai_recruitment_platform.dto.InterviewQuestionRequest;
import com.saicharan.ai_recruitment_platform.dto.InterviewQuestionResponse;
import com.saicharan.ai_recruitment_platform.entity.InterviewQuestion;
import com.saicharan.ai_recruitment_platform.entity.InterviewRound;
import com.saicharan.ai_recruitment_platform.repository.InterviewQuestionRepository;
import com.saicharan.ai_recruitment_platform.repository.InterviewRoundRepository;
import com.saicharan.ai_recruitment_platform.service.InterviewQuestionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterviewQuestionServiceImpl implements InterviewQuestionService {

    private final InterviewQuestionRepository interviewQuestionRepository;
    private final InterviewRoundRepository interviewRoundRepository;


    public InterviewQuestionServiceImpl(
            InterviewQuestionRepository interviewQuestionRepository,
            InterviewRoundRepository interviewRoundRepository
    ) {
        this.interviewQuestionRepository = interviewQuestionRepository;
        this.interviewRoundRepository = interviewRoundRepository;
    }


    @Override
    public List<InterviewQuestionResponse> getAllQuestions() {

        List<InterviewQuestion> questions = interviewQuestionRepository.findAll();

        return questions.stream()
                .map(question -> {

                    InterviewQuestionResponse response = new InterviewQuestionResponse();

                    response.setId(question.getId());
                    response.setQuestionText(question.getQuestionText());
                    response.setCategory(question.getCategory());
                    response.setDifficulty(question.getDifficulty());

                    return response;

                })
                .toList();
    }


    @Override
    public InterviewQuestionResponse getQuestionById(Long id) {

        InterviewQuestion question = interviewQuestionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Interview question not found"));

        InterviewQuestionResponse response = new InterviewQuestionResponse();

        response.setId(question.getId());
        response.setQuestionText(question.getQuestionText());
        response.setCategory(question.getCategory());
        response.setDifficulty(question.getDifficulty());

        return response;
    }


    @Override
    public InterviewQuestionResponse updateQuestion(Long id, InterviewQuestionRequest request) {

        InterviewQuestion question = interviewQuestionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Interview question not found"));

        question.setQuestionText(request.getQuestionText());
        question.setCategory(request.getCategory());
        question.setDifficulty(request.getDifficulty());

        InterviewQuestion updatedQuestion = interviewQuestionRepository.save(question);

        InterviewQuestionResponse response = new InterviewQuestionResponse();

        response.setId(updatedQuestion.getId());
        response.setQuestionText(updatedQuestion.getQuestionText());
        response.setCategory(updatedQuestion.getCategory());
        response.setDifficulty(updatedQuestion.getDifficulty());

        return response;
    }


    @Override
    public void deleteQuestion(Long id) {

        InterviewQuestion question = interviewQuestionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Interview question not found"));

        interviewQuestionRepository.delete(question);
    }


    @Override
    public InterviewQuestionResponse createQuestion(InterviewQuestionRequest request) {

        InterviewRound interviewRound = interviewRoundRepository.findById(
                request.getInterviewRoundId()
        ).orElseThrow(() ->
                new RuntimeException("Interview round not found")
        );


        InterviewQuestion question = new InterviewQuestion();

        question.setQuestionText(request.getQuestionText());
        question.setCategory(request.getCategory());
        question.setDifficulty(request.getDifficulty());
        question.setInterviewRound(interviewRound);


        InterviewQuestion savedQuestion = interviewQuestionRepository.save(question);


        InterviewQuestionResponse response = new InterviewQuestionResponse();

        response.setId(savedQuestion.getId());
        response.setQuestionText(savedQuestion.getQuestionText());
        response.setCategory(savedQuestion.getCategory());
        response.setDifficulty(savedQuestion.getDifficulty());

        return response;
    }
}