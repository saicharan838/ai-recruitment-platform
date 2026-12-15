package com.saicharan.ai_recruitment_platform.dto.ai;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AIInterviewQuestionResponse {

    @JsonAlias({"questionText0"})
    private String questionText;

    private String category;

    private String difficulty;

}