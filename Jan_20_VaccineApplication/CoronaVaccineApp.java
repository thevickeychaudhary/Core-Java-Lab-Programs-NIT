package Jan_20_VaccineApplication;

public class CoronaVaccineApp {
    public static void main(String[] args) {
        // Create two User objects
        User user1 = new User("Ramesh", 25, false);
        User user2 = new User("Suresh", 16, true);

        // Simulate concurrent user interactions using threads
        Thread thread1 = new Thread(() -> {
            try {
                user1.bookDose();
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        });

        Thread thread2 = new Thread(() -> {
            try {
                user2.bookDose();
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        });

        // Start the threads
        thread1.start();
        thread2.start();

        // Wait for threads to finish
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("Vaccine booking simulation completed.");
    }
}