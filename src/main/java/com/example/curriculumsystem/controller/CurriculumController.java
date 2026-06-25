package com.example.curriculumsystem.controller;

import com.example.curriculumsystem.Dto.CourseInfoDto;
import com.example.curriculumsystem.Dto.RequiredCourseDto;
import com.example.curriculumsystem.entity.Course;
import com.example.curriculumsystem.entity.Major;
import com.example.curriculumsystem.service.CurriculumService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class CurriculumController {
    private final CurriculumService service;

    public CurriculumController(CurriculumService service) {
        this.service = service;
    }

    @GetMapping("/required-courses")
    public Map<String, Object> getRequiredCourses(
            @RequestParam String majorName,
            @RequestParam(required = false) String univName) {
        List<RequiredCourseDto> data = service.getRequiredCourses(majorName, univName);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("data", data);
        res.put("count", data.size());
        return res;
    }

    @GetMapping("/course-info")
    public Map<String, Object> getCourseInfo(@RequestParam String courseName) {
        List<CourseInfoDto> data = service.getCourseInfo(courseName);
        Map<String, Object> res = new HashMap<>();
        res.put("success", !data.isEmpty());
        res.put("data", data);
        res.put("count", data.size());
        return res;
    }

    @GetMapping("/total-credits")
    public Map<String, Object> getTotalCredits(
            @RequestParam String majorName,
            @RequestParam(required = false) String univName) {
        return service.getMajorTotalCredits(majorName, univName);
    }

    @GetMapping("/majors-by-course")
    public Map<String, Object> getMajorsByCourse(@RequestParam String courseName) {
        List<Map<String, Object>> data = service.getMajorsByCourse(courseName);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("data", data);
        res.put("count", data.size());
        return res;
    }

    @GetMapping("/search/detailed")
    public Map<String, Object> searchCoursesDetailed(@RequestParam String keyword) {
        List<Map<String, Object>> data = service.searchCoursesWithUniversity(keyword);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("data", data);
        res.put("count", data.size());
        return res;
    }

    @GetMapping("/college-majors")
    public Map<String, Object> getCollegeMajors(@RequestParam String collegeId) {
        List<Major> data = service.getCollegeMajors(collegeId);
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("data", data);
        return res;
    }

    @GetMapping("/majors")
    public Map<String, Object> getAllMajors() {
        List<Map<String, Object>> data = service.getAllMajors();
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("data", data);
        res.put("count", data.size());
        return res;
    }

    @GetMapping("/universities")
    public Map<String, Object> getAllUniversities() {
        List<Map<String, Object>> data = service.getAllUniversities();
        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("data", data);
        res.put("count", data.size());
        return res;
    }
}