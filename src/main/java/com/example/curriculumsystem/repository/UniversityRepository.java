package com.example.curriculumsystem.repository;

import com.example.curriculumsystem.entity.university;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UniversityRepository extends JpaRepository<university, String> {
}