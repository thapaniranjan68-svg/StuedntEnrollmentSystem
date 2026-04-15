package edu.its206;

import java.time.LocalDate;

// Enrolment class
public class Enrolment {

    private Student student;
    private Course course;
    private LocalDate enrolmentDate;

    // Constructor
    public Enrolment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.enrolmentDate = LocalDate.now();

        // Try to add student to course
        course.addStudent(student);
    }

    // Display enrolment details
    public void displayEnrolmentDetails() {

        System.out.println("\n--- Enrolment Details ---");
        System.out.println("Student: " + student.getName());
        System.out.println("Course: " + course.getCourseName());
        System.out.println("Date: " + enrolmentDate);
    }
}