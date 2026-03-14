package com;

// Legacy placeholder: this file was an accidental Student class in package `com`.
// Your active code uses `com.kluniversity.Student`. Keeping this placeholder
// avoids accidental public class/name conflicts. Delete this file if you prefer.

class LegacyStudent {

    private int studentId;
    private String name;
    private String course;
    private int year;

    // Constructor
    LegacyStudent() {
        this.studentId = 1;
        this.name = "P.S.Ashish";
    }

    // Setter Injection
    void setCourse(String course) {
        this.course = course;
    }

    void setYear(int year) {
        this.year = year;
    }

    int getStudentId() { return studentId; }
    String getName() { return name; }
    String getCourse() { return course; }
    int getYear() { return year; }

    @Override
    public String toString() {
        return "LegacyStudent [studentId=" + studentId + ", name=" + name +
               ", course=" + course + ", year=" + year + "]";
    }
}