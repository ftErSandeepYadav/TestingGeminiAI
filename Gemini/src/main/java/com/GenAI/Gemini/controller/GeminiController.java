package com.GenAI.Gemini.controller;

import com.GenAI.Gemini.Service.GeminiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ask-ai")
public class GeminiController {

    private final GeminiService geminiService;

    public GeminiController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @GetMapping
    public String getRespones(@RequestParam String promt) {
        // This is a placeholder implementation
        String ans = geminiService.generateResponse(promt);
        System.out.println(ans);
        return ans ;
    }

}
