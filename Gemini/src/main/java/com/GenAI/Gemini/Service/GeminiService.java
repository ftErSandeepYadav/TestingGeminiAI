package com.GenAI.Gemini.Service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GeminiService {
    private final Client geminiClient;

    public String generateResponse(String prompt) {
        // Use the geminiClient to generate a response based on the prompt
        GenerateContentResponse response = geminiClient.models.generateContent(
                "gemini-1.5-flash",
                prompt,
                null
        );

        // This is a placeholder implementation
        System.out.println("Generated response for: " + prompt);
        System.out.println(response.text());
        return response.text();
    }

}
