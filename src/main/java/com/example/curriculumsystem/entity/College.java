package com.example.curriculumsystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "college")
public class College {
    @Id
    @Column(name = "college_id")
    private String collegeId;

    @Column(name = "college_name", nullable = false)
    private String collegeName;

    public String getCollegeId() { return collegeId; }
    public void setCollegeId(String collegeId) { this.collegeId = collegeId; }
    public String getCollegeName() { return collegeName; }
    public void setCollegeName(String collegeName) { this.collegeName = collegeName; }
}