package com.example.curriculumsystem.controller;

import com.example.curriculumsystem.service.CurriculumService;
import com.example.curriculumsystem.service.NaturalLangiageService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/compare")
public class CrossCompareController {
    private final CurriculumService curriculumService;
    private final NaturalLangiageService nlpService;

    public CrossCompareController(CurriculumService curriculumService, NaturalLangiageService nlpService) {
        this.curriculumService = curriculumService;
        this.nlpService = nlpService;
    }

    @GetMapping("/courses")
    public Map<String, Object> compareCourses(@RequestParam String majorName) {
        List<Map<String, Object>> data = curriculumService.compareCourses(majorName);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("data", data);
        res.put("count", data.size());
        return res;
    }

    @GetMapping("/credits")
    public Map<String, Object> compareCredits(@RequestParam String majorName) {
        List<Map<String, Object>> data = curriculumService.compareCredits(majorName);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("data", data);
        return res;
    }

    @PostMapping("/nlp-query")
    public Object nlpQuery(@RequestBody Map<String, String> request) {
        return nlpService.query(request.get("question"));
    }
}