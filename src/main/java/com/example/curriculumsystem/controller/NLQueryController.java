package com.example.curriculumsystem.controller;

import com.example.curriculumsystem.service.NaturalLangiageService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/nl")
public class NLQueryController {

    private final NaturalLangiageService nlService;

    public NLQueryController(NaturalLangiageService nlService) {
        this.nlService = nlService;
    }

    @PostMapping("/query")
    public Map<String, Object> query(@RequestBody Map<String, String> request) {
        String question = request.get("question");
        if (question == null || question.trim().isEmpty()) {
            return Map.of("success", false, "error", "请输入问题");
        }
        return nlService.query(question);
    }
}