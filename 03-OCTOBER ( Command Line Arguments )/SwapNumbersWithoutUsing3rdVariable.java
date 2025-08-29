/*
Q4) Write a program to swap to numbers without using 3rd variable using 
    command line argument.
*/

public class SwapNumbersWithoutUsing3rdVariable
{
	public static void main(String [] args)
	{
		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("swap number are without using 3rd variable : "+a+" "+b);
		
		
	}	
}