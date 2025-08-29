package com.banking_system;

public class BankDemo {

	public static void main(String[] args)
	{

      SavingsAccount sc = new SavingsAccount(122,10000, 500);
      sc.deposite(1000);
      
      
      CheckingAccount ac = new CheckingAccount(150, 200000, 1000); 

	}

}
