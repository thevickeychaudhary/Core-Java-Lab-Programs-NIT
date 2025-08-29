package lab_30_Dec_Exception;

import java.util.*;
class DivisionExample
{
	public static int performDivision(int a,int b)
	{
		
		return a/b;
		
	}
}



public class ArithmeticEcxeptionDemo
{
	public static void main (String args[])
	{
     Scanner sc = new Scanner(System.in);  
      System.out.println("Enter a value :");
      int a = sc.nextInt();
      System.out.println("Enter b value :");
      int b = sc.nextInt();
	  
	  
	  try 
	  {
		 
		  System.out.println("Result of division : "+DivisionExample.performDivision(a,b));
	  }
	  catch(Exception e)
	  {
		  System.out.println("ArithmeticException caught : Division by zero :  divided = "+a+"divisor ="+b);
		  
	  }
    }
}
