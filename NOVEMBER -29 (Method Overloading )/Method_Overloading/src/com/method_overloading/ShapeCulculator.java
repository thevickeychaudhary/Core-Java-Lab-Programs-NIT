package com.method_overloading;

public class ShapeCulculator   // BLC Class
{
   public int calculateArea(int length, int width)
   {
	   if(length <=0 || width <=0)
	   {
		   System.out.println("Negative side length for square");
		   System.exit(0);
	   }
	   
		   return length*width;
	   
	 
   }
   public double calculateArea(double radius)
   {
	   if(radius<=0)
	   {
		   System.out.println("Negative length or width for rectangle");
		   System.exit(0);
	   }
	   return 3.14*radius*radius;
   }
   
   
}
