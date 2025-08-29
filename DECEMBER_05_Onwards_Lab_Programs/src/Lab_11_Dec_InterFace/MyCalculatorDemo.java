package Lab_11_Dec_InterFace;

import java.util.*;
interface AdvanceArithmetic
{
	
	int divisorSum(int a); // abstract method (public + abstarct )
	
}

class MyCalculator implements AdvanceArithmetic
{
	
	@Override
	public int divisorSum(int a) 
	{
		int sum =0;
		if(a<=0)
		{
					System.out.println("Input must be a positive integer.");
					System.exit(0);
					
		}
		
		else 
		{
		    for(int i=1;i<=a;i++)
		    {
			    if(a%i==0)
			    {
				   sum=sum+i;
			    }
		   }
		
	    }
		return sum;
	}
	
}
public class MyCalculatorDemo 
{
    public static void main (String args[])
    {
    	MyCalculator m1 = new MyCalculator();
    	int check=0;
    	Scanner sc = new Scanner(System.in);
    	System.out.print("Enter a number = ");
    	String x=sc.next();
    	x=x.toLowerCase();
    	for(int i=0;i<x.length();i++) {
    		char ch=x.charAt(i);
    		int z=ch;
    		if(z>=97&&z<=122) {
    			check=1;
    			System.out.println("Invalid Input");
    			System.exit(0);
    		}
    	}
    	int a=Integer.parseInt(x);
    	
    	System.out.println("Sum of divsorsum is = "+m1.divisorSum(a));
    	
    }
}
