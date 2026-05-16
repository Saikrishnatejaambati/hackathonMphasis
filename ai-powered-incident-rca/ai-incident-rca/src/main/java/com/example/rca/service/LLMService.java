package com.example.rca.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class LLMService {

    private final ChatClient chatClient;

    public LLMService(
            ChatClient.Builder builder
    ) {

        this.chatClient = builder.build();
    }

    public String runAgent(
            String role,
            String context
    ) {

        String prompt = """
                You are acting as: %s

                Analyze ONLY your assigned operational domain.

                Keep response concise and technical.

                DO NOT generate:
                - Root cause
                - Impact
                - Recommendations

                Context:
                %s
                """.formatted(role, context);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }

    public String analyzeIncident(
            String context
    ) {

        String prompt = """
                You are an expert Site Reliability Engineer.

                Analyze the operational incident.

                Return:
                1. Root Cause
                2. Impact
                3. Recommendation

                Context:
                %s
                """.formatted(context);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }

    public String summarize(
            String context
    ) {

        String prompt = """
                Generate a concise executive summary.

                Context:
                %s
                """.formatted(context);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}