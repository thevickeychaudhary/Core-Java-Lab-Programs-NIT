package Payement;

class Payment1 
{
	
	public void processPayemnt()
	{
		System.out.println("Generic payment processing message.");
	}

}

class CreditCardPayment extends Payment1
{
       public void processPayemnt()
       {
    	   System.out.println("Processing credit card payment");
       }
}

class Paypal extends Payment1
{
	 public void processPayemnt()
     {
  	   System.out.println("Processing paypal payment");
     }
}

class BankTransferPayment extends Payment1
{
	public void processPayment()
	{
		System.out.println("Processing Bank Transfer Payment");
	}
}
public class Payment
{
	public static void main(String ars[])
	{
		Payment1 payment = null;
		
		payment = new Payment1();
		
		CreditCardPayment	payment1 = new CreditCardPayment();
		Paypal	payment2 = new Paypal();
		BankTransferPayment payment3 = new BankTransferPayment();
		processMultiplePayments(payment1,payment2,payment3);	
	}
	public static void processMultiplePayments(Payment1 ...payment)
	{
		for(Payment1 p1: payment){
		p1.processPayemnt();
			
		}
	}
}
