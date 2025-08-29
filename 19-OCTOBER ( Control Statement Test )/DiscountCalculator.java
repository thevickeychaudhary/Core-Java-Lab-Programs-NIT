/*
DiscountCalculator
Program 4 [ Set A ]



Determine Discount Based on Age and Membership Status
Write a program that calculates a discount for a customer based on their age and 
membership status using nested if statements.

If the customer is under 18, they receive a 10% discount.
If the customer is between 18 and 60 years old, they receive a 5% discount only if they are a member.
If the customer is over 60, they get a 20% discount regardless of membership status.
If the customer is between 18 and 60 and not a member, they get no discount.
Problem:

Given a customer's age and membership status (true for member, false for non-member), determine the discount they are eligible for.
Input:

An integer age and a boolean isMember (true or false).
Output:

Print the discount percentage the customer is eligible for.
Example Input 1:

age = 16, isMember = true
Example Output 1:

Discount: 10%
Example Input 2:

age = 25, isMember = false
Example Output 2:

Discount: 0%
Example Input 3:

age = 70, isMember = false
Example Output 3:

Discount: 20%
Hint:
*/
import java.util.*;

public class DiscountCalculator
{
    public static void main(String [] args)
    {
		Scanner sc = new Scanner(System.in);
		System.out.print("Age = ");
		int age = sc.nextInt();
		System.out.print("isMember = ");
        boolean isMember = sc.nextBoolean();
		
		isMemberShip(age,isMember);
    }
	
	
	
	public static void isMemberShip(int age,boolean isMember)
	{
		
		if(age<18 && isMember==true)
		{
          System.out.println("Discount is 10%");  
		}
		else if (age>60 && isMember==true)
		{
			System.out.println("Discount is 20%");
		}
		else if ((age>18 || age<60) && isMember==true)
		{
			System.out.println("Discount is 5%");
		}
		else

		{
			System.out.println("Discount is 0%");
		}
		
		
		
	}
	
	
}