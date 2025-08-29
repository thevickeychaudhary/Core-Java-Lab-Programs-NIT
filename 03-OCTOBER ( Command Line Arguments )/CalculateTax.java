
//  5) Write a program to calculate the tax for a taxable income of Rs.   
//9,90,000, if the tax rate is fixed at 4.9%

public class CalculateTax
{
	public static void main (String []args)
	{
		int x = Integer.parseInt(args[0]);
		
	    double taxrate = 4.9;
		
		double tax =  x*4.9/100;
		
		System.out.print("Taxable income is : "+tax);
	}
}