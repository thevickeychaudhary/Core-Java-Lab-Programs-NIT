/*
FindHighestCommonFactor
Program 3 [ Set A ]



Write a program that takes two integers as input and calculates their HCF (Highest Common Factor) using a for loop.

Definition:

The HCF of two numbers is the largest number that divides both of them without leaving a remainder.
Example:

For numbers 12 and 18, the HCF is 6, as 6 is the largest number that divides both 12 and 18 without leaving any remainder.
Task:
Take two numbers as input from the user.
Use a for loop to find the HCF of those two numbers.
Print the HCF of the two numbers.
Input:
Two integers, a and b.
Output:
The HCF of the two integers.

Test Case1
---------
Input:

12
18
Output:

The HCF of 12 and 18 is: 6
*/
import java.util.*;

public class FindHighestCommanFactor
{
	public static void main(String []args)
	{
		Scanner sc = new Scanner (System.in);
		System.out.print("Enter first Interger :");
		int first = sc.nextInt();
		System.out.print("Enter Second Interger :");
		int second = sc.nextInt();
        
		factor(first,second);
	}
	
	public static void factor(int first ,int second)
	{
	    
		
		int hcf = 1; 
		   for(int i=1;i<=Math.min(first,second);i++)
		   {
			if(first%i==0 && second%i==0)
			   {
				hcf = i;
			   }
		   }
		   
		    System.out.println("The hcf of "+first+" and "+second+" is : "+hcf);
	}
}
