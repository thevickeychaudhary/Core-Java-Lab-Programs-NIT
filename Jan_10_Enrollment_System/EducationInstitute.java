package Jan_10_Enrollment_System;

public class EducationInstitute {
    private Course[] courses;
    private Offer[] offers;

    // Constructor to initialize courses and offers
    public EducationInstitute() {
        // Hardcoded courses
        courses = new Course[]{
            new Course(1, "Mathematics", 1000.0),
            new Course(2, "Science", 1200.0),
            new Course(3, "English", 900.0)
        };

        // Hardcoded offers
        offers = new Offer[]{
            new Offer("Special discount: Get 20% off on all courses!"),
            new Offer("Limited time offer: Enroll in any two courses and get one course free!")
        };
    }

    // Getter for courses
    public Course[] getCourses() {
        return courses;
    }

    // Getter for offers
    public Offer[] getOffers() {
        return offers;
    }

    // Method to enroll a student in a course
    public synchronized void enrollStudentInCourse(int courseId, String studentName) {
        for (Course course : courses) {
            if (course.getCourseId() == courseId) {
                System.out.println(studentName + " has enrolled in the course: " + course.getCourseName());
                return;
            }
        }
        System.out.println("Course with ID " + courseId + " not found.");
    }
}