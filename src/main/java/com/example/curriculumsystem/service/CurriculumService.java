package com.example.curriculumsystem.service;

import com.example.curriculumsystem.Dto.CourseInfoDto;
import com.example.curriculumsystem.Dto.RequiredCourseDto;
import com.example.curriculumsystem.entity.Course;
import com.example.curriculumsystem.entity.Major;
import com.example.curriculumsystem.repository.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CurriculumService {
    private final MajorCourseRepository majorCourseRepository;
    private final CourseRepository courseRepository;
    private final MajorRepository majorRepository;

    public CurriculumService(MajorCourseRepository majorCourseRepository,
                             CourseRepository courseRepository,
                             MajorRepository majorRepository) {
        this.majorCourseRepository = majorCourseRepository;
        this.courseRepository = courseRepository;
        this.majorRepository = majorRepository;
    }

    public List<RequiredCourseDto> getRequiredCourses(String majorName, String univName) {
        List<RequiredCourseDto> courses = new ArrayList<>();
        List<Object[]> results = majorCourseRepository.findRequiredCoursesByMajorName(majorName, univName);
        for (Object[] row : results) {
            RequiredCourseDto dto = new RequiredCourseDto();
            dto.setElementId(row[0] != null ? row[0].toString() : "");
            dto.setElementName(row[1] != null ? row[1].toString() : "");
            dto.setElementType(row[2] != null ? row[2].toString() : "");
            dto.setCredits(row[3] != null ? ((Number) row[3]).floatValue() : 0f);
            dto.setHoursTotal(row[4] != null ? ((Number) row[4]).intValue() : 0);
            dto.setHoursWeekly(row[5] != null ? ((Number) row[5]).floatValue() : 0f);
            dto.setCourseNature(row[6] != null ? row[6].toString() : "必修");
            courses.add(dto);
        }
        return courses;
    }

    public List<CourseInfoDto> getCourseInfo(String courseName) {
        List<CourseInfoDto> courses = new ArrayList<>();
        List<Object[]> results = courseRepository.findCourseInfoWithUniversity(courseName);
        Map<String, CourseInfoDto> uniqueMap = new LinkedHashMap<>();
        for (Object[] row : results) {
            String id = row[0] != null ? row[0].toString() : "";
            if (uniqueMap.containsKey(id)) continue;
            CourseInfoDto dto = new CourseInfoDto();
            dto.setElementId(id);
            dto.setElementName(row[1] != null ? row[1].toString() : "");
            dto.setElementType(row[2] != null ? row[2].toString() : "");
            dto.setCredits(row[3] != null ? ((Number) row[3]).floatValue() : 0f);
            dto.setHoursWeekly(row[4] != null ? ((Number) row[4]).floatValue() : 0f);
            dto.setHoursTotal(row[5] != null ? ((Number) row[5]).intValue() : 0);
            // 一门课可能被多个学校开设，合并学校名称
            String univ = row[6] != null ? row[6].toString() : "";
            if (dto.getUnivName() == null) {
                dto.setUnivName(univ);
            } else if (!dto.getUnivName().contains(univ)) {
                dto.setUnivName(dto.getUnivName() + "、" + univ);
            }
            uniqueMap.put(id, dto);
        }
        courses.addAll(uniqueMap.values());
        return courses;
    }

    public Map<String, Object> getMajorTotalCredits(String majorName, String univName) {
        Map<String, Object> result = new HashMap<>();
        List<Map<String, Object>> list = new ArrayList<>();
        List<Object[]> results = majorCourseRepository.findMajorCredits(majorName, univName);
        for (Object[] row : results) {
            Map<String, Object> item = new HashMap<>();
            item.put("univName", row[0] != null ? row[0].toString() : "");
            item.put("majorName", row[1] != null ? row[1].toString() : "");
            item.put("totalCredits", row[2] != null ? ((Number) row[2]).floatValue() : 0f);
            list.add(item);
        }
        result.put("success", true);
        result.put("data", list);
        return result;
    }

    public List<Map<String, Object>> getMajorsByCourse(String courseName) {
        List<Map<String, Object>> majors = new ArrayList<>();
        List<Object[]> results = majorCourseRepository.findMajorsByCourseName(courseName);
        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("majorName", row[0] != null ? row[0].toString() : "");
            map.put("univName", row[1] != null ? row[1].toString() : "");
            majors.add(map);
        }
        return majors;
    }

    public List<Map<String, Object>> searchCoursesWithUniversity(String keyword) {
        List<Map<String, Object>> results = new ArrayList<>();
        List<Object[]> data = courseRepository.searchCoursesWithUniversity(keyword);
        for (Object[] row : data) {
            Map<String, Object> map = new HashMap<>();
            map.put("elementId", row[0] != null ? row[0].toString() : "");
            map.put("elementName", row[1] != null ? row[1].toString() : "");
            map.put("elementType", row[2] != null ? row[2].toString() : "");
            map.put("univNames", row[3] != null ? row[3].toString() : "未知");
            results.add(map);
        }
        return results;
    }

    public List<Major> getCollegeMajors(String collegeId) {
        return majorRepository.findByCollegeId(collegeId);
    }

    public List<Map<String, Object>> getAllMajors() {
        List<Map<String, Object>> result = new ArrayList<>();
        List<Object[]> results = majorRepository.findAllMajorsWithUniv();
        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("majorId", row[0] != null ? row[0].toString() : "");
            map.put("majorName", row[1] != null ? row[1].toString() : "");
            map.put("univName", row[2] != null ? row[2].toString() : "");
            result.add(map);
        }
        return result;
    }

    public List<Map<String, Object>> getAllUniversities() {
        List<Map<String, Object>> result = new ArrayList<>();
        List<Object[]> results = majorRepository.findAllUniversities();
        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("univId", row[0] != null ? row[0].toString() : "");
            map.put("univName", row[1] != null ? row[1].toString() : "");
            result.add(map);
        }
        return result;
    }

    public List<Map<String, Object>> compareCourses(String majorName) {
        List<Map<String, Object>> result = new ArrayList<>();
        List<Object[]> results = majorCourseRepository.compareCourseSet(majorName);
        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("univId", row[0] != null ? row[0].toString() : "");
            map.put("courseName", row[1] != null ? row[1].toString() : "");
            map.put("nature", row[2] != null ? row[2].toString() : "");
            map.put("credits", row[3] != null ? ((Number) row[3]).floatValue() : 0f);
            result.add(map);
        }
        return result;
    }

    public List<Map<String, Object>> compareCredits(String majorName) {
        List<Map<String, Object>> result = new ArrayList<>();
        List<Object[]> results = majorCourseRepository.compareTotalCredits(majorName);
        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("univName", row[0] != null ? row[0].toString() : "");
            map.put("credits", row[1] != null ? ((Number) row[1]).floatValue() : 0f);
            result.add(map);
        }
        return result;
    }
}