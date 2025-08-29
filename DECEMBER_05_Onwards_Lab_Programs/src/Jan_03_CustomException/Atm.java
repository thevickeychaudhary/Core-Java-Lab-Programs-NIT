package Jan_03_CustomException;

import java.util.*;

@SuppressWarnings("serial")
class  InsufficientFundsException extends Exception
{
	public InsufficientFundsException()
	{
		super();
	}
	public InsufficientFundsException(String iFund)
	{
		
	     super(iFund);	
	}
}
@SuppressWarnings("serial")
class InvalidAmountException extends RuntimeException
{
	public InvalidAmountException()
	{
		super();
	}
	public InvalidAmountException(String IAmount)
	{
		super(IAmount);
	}
}
@SuppressWarnings("serial")
class AccountNotFoundException extends Exception
{
	public AccountNotFoundException()
	{
		super();
	}
	public AccountNotFoundException(String accNumber)
	{
		super(accNumber);
	}
}
@SuppressWarnings("serial")
class LoanNotAllowedException extends RuntimeException
{
	public LoanNotAllowedException()
	{
		super();
	}
	public LoanNotAllowedException(String loan)
	{
		super(loan);
	}
}

//import java.util.Scanner;

public class Atm {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(123, 1000);
        BankAccount b2 = new BankAccount(130, 2000);

        Customer c = new Customer("Vicky Chaudhary", b1);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Select an option : ");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer");
            System.out.println("4. Loan Application");
            System.out.println("5. Check Balance ");
            System.out.println("6. Exit");

            System.out.print("Enter Your option : ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: // Deposit
                    System.out.println("Enter deposit amount :");
                    try {
                        double am = sc.nextDouble();
                        b1.deposit(am);
                        System.out.println("Deposit successful! Current balance: " + c.getAccount().getBalance());
                    } catch (InvalidAmountException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2: // Withdraw
                    System.out.println("Enter withdrawal amount :");
                    try {
                        double w = sc.nextDouble();
                        b1.withdraw(w);
                        System.out.println("Withdrawal successful! Current balance: " + c.getAccount().getBalance());
                    } catch (InvalidAmountException | InsufficientFundsException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3: // Transfer
                    System.out.println("Enter the amount to Transfer : ");
                    double amount = sc.nextDouble();
                    System.out.println("Enter the target account number : ");
                    long ac = sc.nextLong();

                    BankAccount targetAccount = null;
                    if (ac == b2.getAccountNumber()) {
                        targetAccount = b2;
                    } else {
                        System.out.println("Error: Target account not found.");
                        break;
                    }

                    try {
                        b1.transfer(targetAccount, amount);
                        System.out.println("Transfer successful! Current balance: " + c.getAccount().getBalance());
                    } catch (InsufficientFundsException | AccountNotFoundException | InvalidAmountException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 4: // Loan Application
                    System.out.println("Enter loan amount :");
                    try {
                        double loanAmount = sc.nextDouble();
                        b1.applyloan(loanAmount);
                        System.out.println("Loan application successful! Current balance: " + c.getAccount().getBalance());
                    } catch (LoanNotAllowedException | InvalidAmountException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 5: // Check Balance
                    System.out.println("Current Balance: " + c.getAccount().getBalance());
                    break;

                case 6: // Exit
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Input. Please try again.");
            }
        }
    }
}