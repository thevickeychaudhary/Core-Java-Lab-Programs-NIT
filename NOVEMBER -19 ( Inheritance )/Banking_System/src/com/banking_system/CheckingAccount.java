package com.banking_system;

class CheckingAccount extends BankAccount
{
    double overdraftLimit;
	public CheckingAccount(int accountNumber, double balance, double overdraftLimit) 
	{
		super(accountNumber, balance);
		
		 this.overdraftLimit=overdraftLimit;
	}

}
