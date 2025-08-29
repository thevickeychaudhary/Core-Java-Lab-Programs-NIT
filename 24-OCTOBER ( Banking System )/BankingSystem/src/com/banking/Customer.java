package com.banking;

public class Customer
{

	private String bankName;
	private String bankCustomerName;
	private String bankAddress;
	private String bankIFSCCode;
	private int    customerAccountNumber;
    private double    currentBalance;
    
    
    public void setDetails(String bankName,String bankCustomerName,String bankAddress,String bankIFSCCode,int customerAccountNumber, double currentBalance)
    {
       	this.bankName = bankName;
       	this.bankCustomerName = bankCustomerName;
       	this.bankAddress = bankAddress;
       	this.bankIFSCCode = bankIFSCCode;
       	this.customerAccountNumber = customerAccountNumber;
       	this.currentBalance = currentBalance;
    	
    }
    
    @Override
	public String toString()
    {
		return "BankBLC [bankName=" + bankName + ", bankCustomerName=" + bankCustomerName + ", bankAddress="
				+ bankAddress + ", bankIFSCCode=" + bankIFSCCode + ", customerAccountNumber=" + customerAccountNumber
				+ ", currentBalance=" + currentBalance + "]";
    }
    
    public void withdraw(double amount)
    {
    	
    	//currentBalance =  currentBalance - amount;
    	 if( currentBalance <= 1000)
    	 {
    		 System.out.println("InsufficientBalance");
    		 
    	 }
    	 
    	 
    	 currentBalance =  currentBalance - amount;
    	 
    	  if(currentBalance < 1000)
    	 {
    		 System.out.println("Maintaince Minimum Balance");
    	 }
    	 else if(currentBalance >= 1000)
    	 {
    		System.out.println("Transaction Successful");

    		System.out.println("Available Balance : Rs ."+currentBalance);
    	 }
      }
    
       public void deposit(double amount)
       {
    	   currentBalance = currentBalance + amount;
    	   
    	   System.out.println("Deposited Successfully. \nAvailable Balance : "+currentBalance);
    	   

       }
       
       public void currentBalance()
       {
    	   System.out.println("Current Balance is : "+currentBalance);
       }
       
       public String displayDetails() {
    		return "BankBLC [bankName=" + bankName + ", bankCustomerName=" + bankCustomerName + ", bankAddress="
    				+ bankAddress + ", bankIFSCCode=" + bankIFSCCode + ", customerAccountNumber=" + customerAccountNumber
    				+ ", currentBalance=" + currentBalance + "]";
    	}
    
}
