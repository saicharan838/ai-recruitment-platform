package com.saicharan.ai_recruitment_platform.service.ai;


import org.springframework.stereotype.Component;


@Component
public class AiExceptionHandler {


    public String handle(Exception e){

        return """
        
        AI service is temporarily unavailable.
        
        Please try again later.
        
        Error:
        %s
        
        """.formatted(
                e.getMessage()
        );

    }

}