package Jan_21_ITC_Bank;

public class Account {
    private int balance = 0; // Initial balance is 0

    // Synchronized method to withdraw money
    public synchronized void withdraw(int amount) {
        // Check if the balance is less than the withdrawal amount
        while (balance < amount) {
            try {
                System.out.println("Insufficient balance. Waiting for deposit...");
                wait(); // Put the current thread into wait state
            } catch (InterruptedException e) {
                System.out.println("Withdraw thread interrupted.");
            }
        }

        // Withdraw the amount
        balance -= amount;
        System.out.println("Withdrawn: " + amount + " | Updated Balance: " + balance);

        // Notify other waiting threads (e.g., depositor)
        notify();
    }

    // Synchronized method to deposit money
    public synchronized void deposit(int amount) {
        // Deposit the amount
        balance += amount;
        System.out.println("Deposited: " + amount + " | Updated Balance: " + balance);

        // Notify the waiting thread (e.g., withdrawer)
        notify();
    }
}