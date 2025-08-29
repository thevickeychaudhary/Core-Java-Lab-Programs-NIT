package lab_31_Dec_EcxeptionHandling;

import java.util.*;
class FinancialTransaction
{
 public void processTransaction(Double amount,long accNumber)
 {
	 try
	 { 
		 if(amount <0 )
		 {
			 throw new IllegalArgumentException("Amount must be a positive number");
			 
		 }
         if(accNumber <0)
         {
        	 throw new NumberFormatException();
         }
		 
		System.out.println("Processing transaction... \nTransaction successful: Amount Rs."+amount +"transferred to account"+accNumber);
	 }
	 catch(NumberFormatException e)
	 {
		System.out.println("Invalid input: Please enter a valid number for transaction amount."); 
	 }
	 catch(IllegalArgumentException e2)
	 {
		 System.out.println("Error processing transaction: Transaction amount must be positive.");
	 }
	 catch(RuntimeException e4)
	 {
		System.out.println("Inbalid Input"); 
	 }
 }

}

public class TransactionDemo
{
   public static void main(String args[])
   {
	   
	   FinancialTransaction t =  new FinancialTransaction();
	   Scanner sc = new Scanner(System.in);
	   Double amount = sc.nextDouble();
	   long accNumber = sc.nextLong();
	   t.processTransaction(amount,accNumber);
   }
}
