/*
Q5) Write a Java program to calculate the factorial of
a number where number must be taken from command line 
argument.
*/

public class FactorialUsingCommandLine
{
	public static void main(String [] args)
	{
		
	   int x = Integer.parseInt(args[0]);
	   int fact = Integer.parseInt(args[1]);
	   
	   while(x!=0)
		{
		   fact=fact*x;
		   x--;
		}
		System.out.println(" Factorail is : "+fact);
	
	}
}