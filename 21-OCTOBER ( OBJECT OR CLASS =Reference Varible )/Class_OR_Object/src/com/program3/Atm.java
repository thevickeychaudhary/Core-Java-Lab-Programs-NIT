package com.program3;

public class Atm {

	String atmBankName;
	String atmHolder;
	String  atmNumber;
	int cvv;
	int pin;
	int balance;
	int withdrawAmount;
	
	public void atmDetils()
	{
		System.out.println("Welcome to "+atmBankName);
		System.out.println("Atm Holder Name : "+atmHolder);
		System.out.println("Atm number is : "+atmNumber);
		System.out.println("Atm cvv is : "+cvv);
		System.out.println("Main balance is : "+balance);
		
	}
	public void Withdraw()
	{
		System.out.println("Withdraw amount is : "+withdrawAmount);
		System.out.println("After withdraw the main Balance is :"+(balance-withdrawAmount));
	}
}
