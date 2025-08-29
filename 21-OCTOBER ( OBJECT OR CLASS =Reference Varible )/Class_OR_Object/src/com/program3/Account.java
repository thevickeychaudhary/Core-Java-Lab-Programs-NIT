package com.program3;

public class Account {
    
	String bankName;
	String accountHoldername;
	String accountNumber;
	String address;
	
	public void accounDetails()
	{
		System.out.println("Welcome to "+bankName);
		System.out.println("Your name is :"+accountHoldername);
		System.out.println(accountHoldername+" account number is : "+accountNumber);
		System.out.println(accountHoldername+" address is : "+address);
		
	}
}
