package com.example.curriculumsystem.repository;

import com.example.curriculumsystem.entity.MajorCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MajorCourseRepository extends JpaRepository<MajorCourse, String> {

    @Query(value = """
        SELECT c.element_id, c.element_name, c.element_type, 
               mc.credits, mc.hours_total, mc.hours_weekly, mc.course_nature
        FROM major_course mc 
        JOIN majors m ON mc.major_id = m.major_id 
        JOIN courses c ON mc.element_id = c.element_id 
        JOIN universities u ON m.univ_id = u.univ_id
        WHERE m.major_name = :majorName AND u.univ_name = :univName AND mc.course_nature = '必修'
        """, nativeQuery = true)
    List<Object[]> findRequiredCoursesByMajorName(@Param("majorName") String majorName,
                                                  @Param("univName") String univName);

    @Query(value = """
        SELECT u.univ_name, m.major_name, m.min_credits
        FROM majors m
        JOIN universities u ON m.univ_id = u.univ_id
        WHERE m.major_name = :majorName 
        AND (:univName IS NULL OR :univName = '' OR u.univ_name = :univName)
        """, nativeQuery = true)
    List<Object[]> findMajorCredits(@Param("majorName") String majorName,
                                    @Param("univName") String univName);

    @Query(value = """
    SELECT DISTINCT u.univ_name, m.major_name
    FROM major_course mc 
    JOIN majors m ON mc.major_id = m.major_id 
    JOIN courses c ON mc.element_id = c.element_id 
    JOIN universities u ON m.univ_id = u.univ_id 
    WHERE c.element_name LIKE %:courseName%
    ORDER BY u.univ_name, m.major_name
    """, nativeQuery = true)
    List<Object[]> findMajorsByCourseName(@Param("courseName") String courseName);

    @Query(value = """
        SELECT m.univ_id, c.element_name, mc.course_nature, mc.credits 
        FROM majors m 
        JOIN major_course mc ON m.major_id = mc.major_id 
        JOIN courses c ON mc.element_id = c.element_id 
        WHERE m.major_name = :majorName AND m.univ_id IN ('U01','U02')
        """, nativeQuery = true)
    List<Object[]> compareCourseSet(@Param("majorName") String majorName);

    @Query(value = """
        SELECT u.univ_name, m.min_credits 
        FROM majors m 
        JOIN universities u ON m.univ_id = u.univ_id 
        WHERE m.major_name = :majorName
        """, nativeQuery = true)
    List<Object[]> compareTotalCredits(@Param("majorName") String majorName);
}