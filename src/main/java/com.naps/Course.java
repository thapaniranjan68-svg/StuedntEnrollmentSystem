package edu.its206;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

// Course class
public class Course {

    private String courseCode;
    private String courseName;
    private int maxCapacity;

    // List to store enrolled students
    private ArrayList<Student> enrolledStudents;

    // Queue for waitlist
    private Queue<Student> waitlist;

    // Constructor
    public Course(String courseCode, String courseName, int maxCapacity) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.maxCapacity = maxCapacity;
        enrolledStudents = new ArrayList<>();
        waitlist = new LinkedList<>();
    }

    // Getters
    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public ArrayList<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public Queue<Student> getWaitlist() {
        return waitlist;
    }

    // Method to add student
    public boolean addStudent(Student student) {

        if (enrolledStudents.size() < maxCapacity) {
            enrolledStudents.add(student);
            return true;
        } else {
            waitlist.add(student);
            System.out.println(student.getName() + " added to WAITLIST for " + courseName);
            return false;
        }
    }

    // Display course details
    public void displayCourseDetails() {

        System.out.println("\nCourse Code: " + courseCode);
        System.out.println("Course Name: " + courseName);
        System.out.println("Maximum Capacity: " + maxCapacity);

        System.out.println("\nEnrolled Students:");
        for (Student s : enrolledStudents) {
            System.out.println("- " + s.getName());
        }

        System.out.println("\nWaitlisted Students:");
        for (Student s : waitlist) {
            System.out.println("- " + s.getName());
        }
    }
}