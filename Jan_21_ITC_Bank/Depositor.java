package Jan_21_ITC_Bank;

public class Depositor extends Thread {
    private Account account;

    // Parameterized constructor
    public Depositor(Account account) {
        this.account = account;
    }

    @Override
    public void run() {
        // Array of deposit amounts
        int[] deposits = { 1000, 500, 200, 300, 1500 };

        // Loop through each deposit amount
        for (int amount : deposits) {
            account.deposit(amount); // Deposit the amount
            try {
                Thread.sleep(1000); // 1-second delay between deposits
            } catch (InterruptedException e) {
                System.out.println("Depositor thread interrupted.");
            }
        }
    }
}