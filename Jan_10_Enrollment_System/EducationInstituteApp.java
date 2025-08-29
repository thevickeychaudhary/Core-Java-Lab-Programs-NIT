package Jan_10_Enrollment_System;

public class EducationInstituteApp {
    public static void main(String[] args) {
        // Create an instance of EducationInstitute
        EducationInstitute institute = new EducationInstitute();

        // Create two students
        Student virat = new Student("Virat", institute);
        Student dhoni = new Student("Dhoni", institute);

        // Start threads for concurrent student interactions
        virat.start();
        dhoni.start();

        // Wait for threads to finish
        try {
            virat.join();
            dhoni.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("Course enrollment simulation completed.");
    }
}