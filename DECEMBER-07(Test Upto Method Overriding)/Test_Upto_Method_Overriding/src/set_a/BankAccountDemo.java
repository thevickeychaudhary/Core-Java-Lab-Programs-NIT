package set_a;

class BankAccount
{
	double currentBalance;
	
	public BankAccount(double currentBalance)
	{
		this.currentBalance=currentBalance;
	   System.out.println("Previous Balance : "+currentBalance);
	}
	
	public void deposit(double amount)
	{
		this.currentBalance = currentBalance+amount;
		System.out.println("deposited Balance : "+amount);
		
		
	}
	public void withdraw(double amount)
	{
		if(currentBalance>amount)
		{
			System.out.println("Withdraw : "+amount);
		   this.currentBalance = currentBalance-amount;
		   System.out.println("Checking account Balance : "+currentBalance);
		   
		}
		else
		{
			System.out.println("Insufficient Fund");
		}
	}
}

class SavingsAccount extends BankAccount
{

	double interestRate;
	public SavingsAccount(double currentBalance,double interestRate) 
	{
		super(currentBalance);
		this.interestRate=interestRate;
		
	}
	public void calculateInterest()
	{
		interestRate = currentBalance*interestRate/100;
		currentBalance = currentBalance+interestRate;
		System.out.println("Interest Rate Added : "+interestRate);
		System.out.println("Saving Account Balance : "+currentBalance);
	}
	
}

class CheckingAccount extends BankAccount
{
	

	public CheckingAccount(double currentBalance) 
	{
		super(currentBalance);
		
		
	}
	
	
	
}

public class BankAccountDemo
{
	public static void main(String args[])
	{
		System.out.println("--------Saving ACCOUNT ------- ");
		SavingsAccount sa = new SavingsAccount(1000.00,2.5);
		sa.deposit(200.00);
		sa.calculateInterest();
		
		System.out.println("------CHECKING  ACCOUNT ------- ");
		CheckingAccount ca = new CheckingAccount(1000.00);
		ca.deposit(300.00);
		ca.withdraw(100.00);
		
		
	}

}
