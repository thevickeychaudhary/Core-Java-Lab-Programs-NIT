/*
2) Write a program to find out the area of Rectangle
where length and  breadth of the Rectangle must be taken 
from user from command line argument..
*/
public class AreaOfRectangleUsingCommandLine
{
	public static void main(String []args)
	{
		int length = Integer.parseInt(args[0]);
		int breadth= Integer.parseInt(args[1]);
		
		int area = length*breadth;
		
		System.out.print("Area of Rectangle : "+area);
	}
		
}