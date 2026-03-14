package com.kluniversity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int studentId;
    private String name;
    private String course;
    private int year;

    @Autowired
    private Certification certification;

    public Student() {
        this.studentId = 1;
        this.name = "P.S.Ashish";
        this.course = "B.Tech CSE";
        this.year = 2;
    }

    public void setCourse(String course) { this.course = course; }
    public void setYear(int year) { this.year = year; }
    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public int getYear() { return year; }
    public Certification getCertification() { return certification; }

    @Override
    public String toString() {
        return "Student [studentId=" + studentId + ", name=" + name +
               ", course=" + course + ", year=" + year +
               ", certification=" + certification + "]";
    }
}