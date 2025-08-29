package lab_30_Dec_Exception;

import java.util.*;

class AreaCalculator
{
	public static double calculateArea(double l,double w)
	{
		if(l<0 || w<0)
		{
			throw new IllegalArgumentException("IllegalArgumentException caught: Dimensions must be positive: length="+l+" width="+w);
		}
		
		
			return l*w;
		
		
	}
}



public class RectangleException 
{
    public static void main(String args[])
    {
    	Scanner sc = new Scanner(System.in);
    	System.out.println("Enter lenght : ");
    	Double l = sc.nextDouble();
    	System.out.println("Enter width : ");
    	Double w = sc.nextDouble();
    	
    	try 
    	{
    		System.out.println("Area of Rectangle is : "+AreaCalculator.calculateArea(l, w));
    	}
    	catch (IllegalArgumentException e)
    	{
    		System.out.println("Catch block start");
    		System.out.println(e.getMessage());
    		//System.out.println(e);
    	//	e.printStackTrace();
    		
    	}
    	System.out.println("Main Method ended");
    }
}
