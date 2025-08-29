package com.banking;
import java.util.*;
public class BankCustomer {

	public static void main(String[] args)
	{
		
		Customer vicky = new Customer();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter your Bank Balance :");
		String bankName = sc.nextLine();
		
		System.out.print("Enter Your Name :");
		String name = sc.nextLine();
		
		System.out.print("Enter your location : ");
		String loc = sc.nextLine();
		
		System.out.println("Enter Ifsc Code : ");
		String ifsc = sc.nextLine();
		
		System.out.println("Enter your Account Number : ");
		int acc = sc.nextInt();
		
		System.out.println("Enter yout current Balance : ");
		double bal = sc.nextDouble();
		
		
         vicky.setDetails(bankName,name,loc,ifsc,acc,bal);
         
         vicky.withdraw(1000);
         
         vicky.deposit(5000);
         vicky.currentBalance();
         
         String display =vicky.displayDetails();
         System.out.println(display);
         
	}

}
