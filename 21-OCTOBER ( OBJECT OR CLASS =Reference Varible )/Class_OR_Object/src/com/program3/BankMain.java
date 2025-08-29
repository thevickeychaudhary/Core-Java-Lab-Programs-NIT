package com.program3;

public class BankMain {

	public static void main(String[] args) {
		
		Account ac = new Account();
		
		ac.bankName = "Punjab National Bank";
		ac.accountHoldername = "Vicky Chaudhary";
		ac.accountNumber = "XXXX9727";
		ac.address = "Bhot , Uchchain, Baharatpur Raj (321303)";
		
		//CALLING BEHAVIOUR
		
		ac.accounDetails();
		
		
		System.out.println("-------------------------------------------------------------------------------------");
		
		// Program 4
		
		Atm a = new Atm();
		
		a.atmBankName = "Punjab National Bank Atm";
		a.atmHolder = "Vicky Chaudhary";
		a.atmNumber = "XXXX3482";
		a.balance = 15000;
		a.cvv = 672;
		a.pin = 1213;
		a.withdrawAmount = 5000;
		
		a.atmDetils();
		a.Withdraw();
		
		
				

	}

}
