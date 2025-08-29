package com.banking_system;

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
    	amount = balance + amount;
    	System.out.println(amount);
      }
      public void withdraw(double amount)
      {
    	
    	
    	if(amount>balance)
    	{
    	System.out.println("Insuffficient fund");
    	}
    	else
    	{
    		amount = balance - balance; 
    	}
      }
      
}
