//package com.banking_system;

class BankAccount
{
      int accountNumber;
      double balance;
      
      public BankAccount(int accountNumber ,double balance)
      {
    	  this.accountNumber = accountNumber;
    	  this.balance = balance;
      }
      public void deposite(double amount)
      {
    	balance = balance + amount;
		System.out.println("After deposite balance is : "+balance);
      }
      public void withdraw(double amount)
      {
    	
    	
    	if(amount>balance)
    	{
    	System.out.println("Insuffficient fund");
    	}
    	else
    	{
    		balance = balance - amount; 
			System.out.println("Balance after withraw : "+balance);
			
    	}
      }
      
}
class CheckingAccount extends BankAccount
{
    double overdraftLimit;
	public CheckingAccount(int accountNumber, double balance, double overdraftLimit) 
	{
		super(accountNumber, balance);
		
		 this.overdraftLimit=overdraftLimit; // 3000
	} 
     public void withdraw(double amount)
	{
		 balance = balance - amount;
		 if(balance<overdraftLimit)
		{
			 System.out.println(" Exceeds overdraft Limit");
		}
		else
		{
			System.out.println("Balance after withdraw : "+balance);
		}
	}

}
 class SavingsAccount extends BankAccount
 {
	 double interestRate;
	public SavingsAccount(int accountNumber, double balance,double interestRate)
	{
		super(accountNumber, balance);
		this.interestRate=interestRate;
		 
	}
	public void addInterest()
	{
		double interest = 12*interestRate;
	    balance = balance*interest;
		System.out.println(" Balance after adding interest :"+balance);
		
	}
	

}

public class BankDemo {

	public static void main(String[] args)
	{

      SavingsAccount sc = new SavingsAccount(45, 10000, 2);
	  sc.addInterest();
	  sc.deposite(2000);
	  sc.withdraw(50000);
      
      System.out.println("----------------------------------------");
      CheckingAccount ac = new CheckingAccount(45, 10000, 3000); 
	  ac.withdraw(1000);

	}

}