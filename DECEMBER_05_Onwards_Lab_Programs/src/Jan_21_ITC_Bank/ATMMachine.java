package Jan_21_ITC_Bank;

public class ATMMachine {
    public static void main(String[] args) {
        // Create an Account object
        Account account = new Account();

        // Create Drawer and Depositor threads
        Drawer drawer = new Drawer(account);
        Depositor depositor = new Depositor(account);

        // Start both threads
        depositor.start();
        drawer.start();

        // Wait for both threads to finish
        try {
            depositor.join();
            drawer.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("ATM simulation completed.");
    }
}