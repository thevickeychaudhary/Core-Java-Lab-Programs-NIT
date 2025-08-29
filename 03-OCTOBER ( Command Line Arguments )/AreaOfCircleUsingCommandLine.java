/*
Q3) Write a program to find out the area of circle by taking the value
    from Command line arguments
*/


public class AreaOfCircleUsingCommandLine
{
	public static void main(String [] args)
	{
		float r = Float.parseFloat(args[0]);
		
		
		 double area = 3.14*r*r;
		
		System.out.println("Are of circle "+area);
	}
}