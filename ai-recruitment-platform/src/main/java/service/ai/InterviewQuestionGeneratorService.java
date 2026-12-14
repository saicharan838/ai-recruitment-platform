package com.saicharan.ai_recruitment_platform.service.ai;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saicharan.ai_recruitment_platform.dto.ai.AIInterviewQuestionResponse;
import com.saicharan.ai_recruitment_platform.entity.*;
import com.saicharan.ai_recruitment_platform.repository.InterviewQuestionRepository;
import com.saicharan.ai_recruitment_platform.repository.InterviewRoundRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class InterviewQuestionGeneratorService {


    private final InterviewRoundRepository interviewRoundRepository;

    private final InterviewQuestionRepository interviewQuestionRepository;

    private final com.saicharan.ai_recruitment_platform.service.ai.InterviewPromptBuilder interviewPromptBuilder;

    private final ChatClient chatClient;

    private final ObjectMapper objectMapper;



    public InterviewQuestionGeneratorService(
            InterviewRoundRepository interviewRoundRepository,
            InterviewQuestionRepository interviewQuestionRepository,
            com.saicharan.ai_recruitment_platform.service.ai.InterviewPromptBuilder interviewPromptBuilder,
            ChatClient.Builder chatClientBuilder,
            ObjectMapper objectMapper
    ) {

        this.interviewRoundRepository = interviewRoundRepository;
        this.interviewQuestionRepository = interviewQuestionRepository;
        this.interviewPromptBuilder = interviewPromptBuilder;
        this.chatClient = chatClientBuilder.build();
        this.objectMapper = objectMapper;

    }




    public String generateQuestions(Long interviewRoundId) {


        InterviewRound interviewRound =
                interviewRoundRepository.findById(interviewRoundId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Interview round not found"
                                )
                        );



        Application application =
                interviewRound.getApplication();


        Job job =
                application.getJob();


        Resume resume =
                application.getResume();



        if(resume == null){

            throw new RuntimeException(
                    "Resume not found for this application"
            );

        }



        String resumeText =
                resume.getExtractedText();



        if(resumeText.length() > 1500){

            resumeText =
                    resumeText.substring(0,1500);

        }



        System.out.println("Job : " + job.getTitle());

        System.out.println(
                "Technologies : "
                        + job.getTechnologies()
        );

        System.out.println(
                "Resume Text : "
                        + resumeText
        );




        String prompt =
                buildPrompt(
                        job,
                        resumeText
                );




        String response =
                chatClient
                        .prompt(prompt)
                        .call()
                        .content();




        System.out.println(
                "========== RAW AI RESPONSE =========="
        );

        System.out.println(response);

        System.out.println(
                "===================================="
        );




        response =
                cleanJsonResponse(response);




        try {


            List<InterviewQuestion> questions =
                    parseAIResponse(
                            response,
                            interviewRound
                    );


            interviewQuestionRepository.saveAll(
                    questions
            );



        }
        catch(Exception e){


            e.printStackTrace();


            throw new RuntimeException(
                    "Failed to process AI generated questions : "
                            + e.getMessage()
            );

        }



        return response;

    }







    private String buildPrompt(
            Job job,
            String resumeText
    ) {


        return """
                You are a technical interviewer.

                Generate exactly 3 interview questions.

                Job Title:
                %s


                Job Technologies:
                %s


                Candidate Resume:
                %s


                Return ONLY valid JSON array.


                STRICT RULES:
                - No markdown.
                - No explanations.
                - No ``` symbols.
                - Do not stop before completing JSON.
                - Close every quote and bracket.
                - Do not use double quotes inside question text.
                - JSON keys must be exactly:
                  questionText, category, difficulty


                Output format:

                [
                  {
                    "questionText": "Explain HashMap internal working",
                    "category": "Java",
                    "difficulty": "Medium"
                  }
                ]

                Generate exactly 3 objects.

                """
                .formatted(
                        job.getTitle(),
                        job.getTechnologies(),
                        resumeText
                );

    }








    private String cleanJsonResponse(String response){


        response =
                response
                        .replace("```json","")
                        .replace("```","")
                        .trim();



        int start =
                response.indexOf("[");



        int end =
                response.lastIndexOf("]");



        if(start != -1 && end != -1){

            response =
                    response.substring(
                            start,
                            end + 1
                    );

        }



        return response;

    }









    private List<InterviewQuestion> parseAIResponse(
            String response,
            InterviewRound interviewRound
    )
            throws Exception {



        List<AIInterviewQuestionResponse> aiQuestions =
                objectMapper.readValue(
                        response,
                        new TypeReference<List<AIInterviewQuestionResponse>>() {}
                );



        List<InterviewQuestion> questions =
                new ArrayList<>();




        for(AIInterviewQuestionResponse aiQuestion : aiQuestions){



            InterviewQuestion question =
                    new InterviewQuestion();



            question.setQuestionText(
                    aiQuestion.getQuestionText()
            );



            question.setCategory(
                    aiQuestion.getCategory()
            );



            question.setDifficulty(
                    aiQuestion.getDifficulty()
            );



            question.setInterviewRound(
                    interviewRound
            );



            questions.add(question);

        }



        return questions;

    }







    public List<InterviewQuestion> getQuestions(Long roundId) {


        return interviewQuestionRepository
                .findByInterviewRoundId(roundId);

    }


}