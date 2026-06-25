package com.example.curriculumsystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "universities")
public class university {
    @Id
    @Column(name = "univ_id")
    private String univId;

    @Column(name = "univ_name", nullable = false, unique = true)
    private String univName;

    public String getUnivId() { return univId; }
    public void setUnivId(String univId) { this.univId = univId; }
    public String getUnivName() { return univName; }
    public void setUnivName(String univName) { this.univName = univName; }
}