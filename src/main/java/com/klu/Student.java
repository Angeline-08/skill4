package com.klu;



import org.springframework.stereotype.Component;

@Component("student")
public class Student {
    private int studentId = 103;
    private String name = "George Russell"; 

    private String course;
    private String year;

    // Default constructor
    public Student() {}

    // Setters
    public void setCourse(String course) { this.course = course; }
    public void setYear(String year) { this.year = year; }

    @Override
    public String toString() {
        return "Student [studentId=" + studentId + ", name=" + name + ", course=" + course + ", year=" + year + "]";
    }
}
