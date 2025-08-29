package Jan_10_Enrollment_System;

public class Course {
    private int courseId;
    private String courseName;
    private double courseFee;

    // Parameterized constructor
    public Course(int courseId, String courseName, double courseFee) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseFee = courseFee;
    }

    // Getters
    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public double getCourseFee() {
        return courseFee;
    }

    // Override toString() method
    @Override
    public String toString() {
        return courseId + ". " + courseName + " - Fee: Rs." + courseFee;
    }
}