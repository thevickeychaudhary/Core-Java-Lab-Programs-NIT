package com.banking_system;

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
		
	}
	

}
