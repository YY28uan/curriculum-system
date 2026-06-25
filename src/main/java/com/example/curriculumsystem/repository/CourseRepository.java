package com.example.curriculumsystem.repository;

import com.example.curriculumsystem.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, String> {

    @Query(value = """
    SELECT DISTINCT c.element_id, c.element_name, c.element_type, 
           mc.credits, mc.hours_weekly, mc.hours_total, u.univ_name
    FROM courses c
    LEFT JOIN major_course mc ON c.element_id = mc.element_id
    LEFT JOIN majors m ON mc.major_id = m.major_id
    LEFT JOIN universities u ON m.univ_id = u.univ_id
    WHERE c.element_name = :courseName
    """, nativeQuery = true)
    List<Object[]> findCourseInfoWithUniversity(@Param("courseName") String courseName);

    @Query(value = """
        SELECT DISTINCT c.element_id, c.element_name, c.element_type, 
               STRING_AGG(DISTINCT u.univ_name, '、') as univ_names
        FROM courses c
        LEFT JOIN major_course mc ON c.element_id = mc.element_id
        LEFT JOIN majors m ON mc.major_id = m.major_id
        LEFT JOIN universities u ON m.univ_id = u.univ_id
        WHERE c.element_name LIKE %:keyword%
        GROUP BY c.element_id, c.element_name, c.element_type
        ORDER BY c.element_name
        LIMIT 100
        """, nativeQuery = true)
    List<Object[]> searchCoursesWithUniversity(@Param("keyword") String keyword);
}