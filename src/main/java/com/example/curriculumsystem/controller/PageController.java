package com.example.curriculumsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/required-courses")
    public String requiredCourses() {
        return "required-courses";
    }

    @GetMapping("/course-info")
    public String courseInfo() {
        return "course-info";
    }

    @GetMapping("/total-credits")
    public String totalCredits() {
        return "total-credits";
    }

    @GetMapping("/majors-by-course")
    public String majorsByCourse() {
        return "majors-by-course";
    }

    @GetMapping("/search")
    public String search() {
        return "search";
    }

    @GetMapping("/compare")
    public String compare() {
        return "compare";
    }
    @GetMapping("/ai-query")
    public String aiQuery() {
        return "ai-query";
    }
}