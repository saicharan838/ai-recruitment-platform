package com.saicharan.ai_recruitment_platform.exception;

public class JobAccessDeniedException extends RuntimeException {

    public JobAccessDeniedException(String message) {
        super(message);
    }

}