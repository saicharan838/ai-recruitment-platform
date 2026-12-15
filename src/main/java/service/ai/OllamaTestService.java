package com.saicharan.ai_recruitment_platform.service.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;


@Service
public class OllamaTestService {


    private final ChatClient chatClient;


    public OllamaTestService(ChatClient.Builder builder) {

        this.chatClient = builder.build();

    }


    public String askAI(String prompt) {

        return chatClient
                .prompt(prompt)
                .call()
                .content();

    }

}