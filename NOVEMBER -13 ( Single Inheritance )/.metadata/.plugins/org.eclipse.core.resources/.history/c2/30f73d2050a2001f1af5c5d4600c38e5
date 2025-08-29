package com.single_inheritance;

class Circle
{
	double radius;
	
	public Circle()// no parameterized constructor
	{
		
	}
	public Circle(double radius) // parameterized constructor
	{
		this.radius = radius;
	}
	public double getArea()  // method
	{
		if(radius < 0)
		{
			return -1;
		}
		else
		{
			return 3.14*(radius*radius);
		}
	}
}
class Cylinder extends Circle
{
	double height;
	
	public Cylinder()
	{
		
	}
	public Cylinder(double radius,double height)
	{
		super(radius);
		this.height = height;
	}
	//if(radius <=0 || height <= 0) {};
	
	public double getVolume()
	{
		
		       if(height <= 0)
		       {
		    	   return -1;
		       }
		       else
		       {
		    	   return 3.14*(radius*radius)*height;
	
		       }
		
	}
}


public class CircleDemo
{

	public static void main(String[] args) 
	{
		Cylinder cl = new Cylinder(5,5); 
		
		double chech1 = cl.getVolume();
		double chech2 = cl.getArea();
		if(chech1!=-1 && chech2!=-1)
		{
		System.out.println("Volume = "+chech1+"\nArea = "+chech2);
		}
		else
		{
			System.out.println("Error Invalid Input");
		}
		
		
	}

}
