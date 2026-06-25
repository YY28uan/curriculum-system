package com.example.curriculumsystem.Dto;

public class RequiredCourseDto {
        private String elementId;
        private String elementName;
        private String elementType;
        private float credits;
        private int hoursTotal;
        private float hoursWeekly;
        private String courseNature;

        public String getElementId() { return elementId; }
        public void setElementId(String elementId) { this.elementId = elementId; }
        public String getElementName() { return elementName; }
        public void setElementName(String elementName) { this.elementName = elementName; }
        public String getElementType() { return elementType; }
        public void setElementType(String elementType) { this.elementType = elementType; }
        public float getCredits() { return credits; }
        public void setCredits(float credits) { this.credits = credits; }
        public int getHoursTotal() { return hoursTotal; }
        public void setHoursTotal(int hoursTotal) { this.hoursTotal = hoursTotal; }
        public float getHoursWeekly() { return hoursWeekly; }
        public void setHoursWeekly(float hoursWeekly) { this.hoursWeekly = hoursWeekly; }
        public String getCourseNature() { return courseNature; }
        public void setCourseNature(String courseNature) { this.courseNature = courseNature; }
}