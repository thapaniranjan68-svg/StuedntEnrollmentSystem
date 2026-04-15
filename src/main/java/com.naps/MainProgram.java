package edu.its206;

public class MainProgram {

    public static void main(String[] args) {

        // Create Students
        Student s1 = new Student(101, "Prashim", "prashim@email.com");
        Student s2 = new Student(103, "Ritesh", "ritesh@email.com");
        Student s3 = new Student(105, "Swagat", "swagat@email.com");

        // Create Courses
        Course c1 = new Course("CS101", "Introduction to Programming", 2);
        Course c2 = new Course("CS102", "Object Oriented Programming", 1);

        // Create Enrolments
        Enrolment e1 = new Enrolment(s1, c1);
        Enrolment e2 = new Enrolment(s2, c1);
        Enrolment e3 = new Enrolment(s3, c1); // Will go to waitlist

        Enrolment e4 = new Enrolment(s1, c2);
        Enrolment e5 = new Enrolment(s2, c2); // Waitlist

        // Display enrolments
        e1.displayEnrolmentDetails();
        e2.displayEnrolmentDetails();
        e3.displayEnrolmentDetails();

        e4.displayEnrolmentDetails();
        e5.displayEnrolmentDetails();

        // Display course details
        c1.displayCourseDetails();
        c2.displayCourseDetails();
    }
}