package com.edusmart.controller;

import com.edusmart.ai.EduSmartAIService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MarketingController {

    private final EduSmartAIService eduSmartAIService;

    public MarketingController(EduSmartAIService eduSmartAIService) {
        this.eduSmartAIService = eduSmartAIService;
    }

    @GetMapping(
            value = "/api/edusmart/publicidad",
            produces = MediaType.TEXT_PLAIN_VALUE
    )
    public String generarPublicidad(
            @RequestParam String tema,
            @RequestParam String audiencia
    ) {
        return eduSmartAIService.generarPublicidad(tema, audiencia);
    }
}