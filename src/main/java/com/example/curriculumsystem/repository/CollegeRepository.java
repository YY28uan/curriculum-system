package com.example.curriculumsystem.repository;

import com.example.curriculumsystem.entity.College;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CollegeRepository extends JpaRepository<College, String> {
}