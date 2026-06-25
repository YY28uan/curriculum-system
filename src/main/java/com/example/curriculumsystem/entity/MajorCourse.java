package com.example.curriculumsystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "major_course")
public class MajorCourse {
    @Id
    @Column(name = "mapping_id")
    private String mappingId;

    @Column(name = "major_id", nullable = false)
    private String majorId;

    @Column(name = "element_id", nullable = false)
    private String elementId;

    @Column(name = "credits")
    private float credits;

    @Column(name = "hours_weekly")
    private float hoursWeekly;

    @Column(name = "hours_total")
    private Integer hoursTotal;

    @Column(name = "course_nature")
    private String courseNature;

    public String getMappingId() { return mappingId; }
    public void setMappingId(String mappingId) { this.mappingId = mappingId; }
    public String getMajorId() { return majorId; }
    public void setMajorId(String majorId) { this.majorId = majorId; }
    public String getElementId() { return elementId; }
    public void setElementId(String elementId) { this.elementId = elementId; }
    public float getCredits() { return credits; }
    public void setCredits(float credits) { this.credits = credits; }
    public float getHoursWeekly() { return hoursWeekly; }
    public void setHoursWeekly(float hoursWeekly) { this.hoursWeekly = hoursWeekly; }
    public Integer getHoursTotal() { return hoursTotal; }
    public void setHoursTotal(Integer hoursTotal) { this.hoursTotal = hoursTotal; }
    public String getCourseNature() { return courseNature; }
    public void setCourseNature(String courseNature) { this.courseNature = courseNature; }
}