package Jan_21_ITC_Bank;

public class Drawer extends Thread {
    private Account account;

    // Parameterized constructor
    public Drawer(Account account) {
        this.account = account;
    }

    @Override
    public void run() {
        // Array of withdrawal amounts
        int[] withdrawals = { 500, 1000, 200, 300, 1500 };

        // Loop through each withdrawal amount
        for (int amount : withdrawals) {
            account.withdraw(amount); // Withdraw the amount
            try {
                Thread.sleep(1000); // 1-second delay between withdrawals
            } catch (InterruptedException e) {
                System.out.println("Drawer thread interrupted.");
            }
        }
    }
}