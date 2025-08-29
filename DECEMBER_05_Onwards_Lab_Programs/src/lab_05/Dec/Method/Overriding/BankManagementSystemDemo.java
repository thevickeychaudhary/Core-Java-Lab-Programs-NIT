package lab_05.Dec.Method.Overriding;

public class BankManagementSystemDemo 
{
     public static void main(String args[])
     {
    	 SavingAccount sa = new SavingAccount("5775885",5799.00,6788.00);
    	 sa.generateStatement();
    	 
    	 CheckingAccount ca = new CheckingAccount("8475785",58589.00,98575.00);
    	 ca.generateStatement();	
    	 
     }
}
