package com.example.curriculumsystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "majors")
public class Major {
    @Id
    @Column(name = "major_id")
    private String majorId;

    @Column(name = "major_code")
    private String majorCode;

    @Column(name = "univ_id", nullable = false)
    private String univId;

    @Column(name = "college_id", nullable = false)
    private String collegeId;

    @Column(name = "major_name", nullable = false)
    private String majorName;

    @Column(name = "min_credits", nullable = false)
    private float minCredits;

    @Column(name = "is_joint_program")
    private Boolean isJointProgram;

    @Column(name = "is_international")
    private Boolean isInternational;

    public String getMajorId() { return majorId; }
    public void setMajorId(String majorId) { this.majorId = majorId; }
    public String getMajorCode() { return majorCode; }
    public void setMajorCode(String majorCode) { this.majorCode = majorCode; }
    public String getUnivId() { return univId; }
    public void setUnivId(String univId) { this.univId = univId; }
    public String getCollegeId() { return collegeId; }
    public void setCollegeId(String collegeId) { this.collegeId = collegeId; }
    public String getMajorName() { return majorName; }
    public void setMajorName(String majorName) { this.majorName = majorName; }
    public float getMinCredits() { return minCredits; }
    public void setMinCredits(float minCredits) { this.minCredits = minCredits; }
    public Boolean getIsJointProgram() { return isJointProgram; }
    public void setIsJointProgram(Boolean isJointProgram) { this.isJointProgram = isJointProgram; }
    public Boolean getIsInternational() { return isInternational; }
    public void setIsInternational(Boolean isInternational) { this.isInternational = isInternational; }
}