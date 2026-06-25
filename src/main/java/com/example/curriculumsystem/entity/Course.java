package com.example.curriculumsystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {
    @Id
    @Column(name = "element_id")
    private String elementId;

    @Column(name = "element_name", nullable = false)
    private String elementName;

    @Column(name = "element_type")
    private String elementType;

    @Column(name = "univ_id")
    private String univId;

    public String getElementId() { return elementId; }
    public void setElementId(String elementId) { this.elementId = elementId; }
    public String getElementName() { return elementName; }
    public void setElementName(String elementName) { this.elementName = elementName; }
    public String getElementType() { return elementType; }
    public void setElementType(String elementType) { this.elementType = elementType; }
    public String getUnivId() { return univId; }
    public void setUnivId(String univId) { this.univId = univId; }
}