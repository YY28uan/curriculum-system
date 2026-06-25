package com.example.curriculumsystem.repository;

import com.example.curriculumsystem.entity.Major;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface MajorRepository extends JpaRepository<Major, String> {

    List<Major> findByCollegeId(String collegeId);

    @Query("SELECT m.majorId, m.majorName, u.univName FROM Major m JOIN university u ON m.univId = u.univId")
    List<Object[]> findAllMajorsWithUniv();

    @Query("SELECT u.univId, u.univName FROM university  u")
    List<Object[]> findAllUniversities();
}