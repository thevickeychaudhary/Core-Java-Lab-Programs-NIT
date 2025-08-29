package Jan_10_Enrollment_System;

public class Student extends Thread {
    private String name;
    private EducationInstitute institute;

    // Constructor
    public Student(String name, EducationInstitute institute) {
        this.name = name;
        this.institute = institute;
    }

    // Method to view available courses and their fees
    public void viewCoursesAndFees() {
        System.out.println("Available Courses:");
        for (Course course : institute.getCourses()) {
            System.out.println(course);
        }
    }

    // Method to view ongoing offers
    public void viewOffers() {
        System.out.println("Ongoing Offers:");
        for (Offer offer : institute.getOffers()) {
            System.out.println(offer.getOfferText());
        }
    }

    // Method to enroll in a course
    public void enrollInCourse(int courseId) {
        institute.enrollStudentInCourse(courseId, name);
    }

    @Override
    public void run() {
        // Simulate student actions
        viewCoursesAndFees();
        viewOffers();
        enrollInCourse(courseIdForEnrollment()); // Simulate enrollment in a course
    }

    // Helper method to simulate course selection
    private int courseIdForEnrollment() {
        // For simplicity, enroll in the first course
        return 1 + (int) (Math.random() * 3); // Randomly select a course ID (1, 2, or 3)
    }
}