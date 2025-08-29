package com.single_inheritance;


class Vehicle
{
	String make;
	String model;
	int year;
	
	public Vehicle(String make,String model,int year)
	{
		this.make = make;
		this.model = model;
		this.year = year;
	}
	
	public void displayDetails()
	{
		System.out.println("The Vechile make by " +make+"\nModel is "+model+"\nMaking year is: "+year);
	}
}
class Car extends Vehicle
{
	int numberOfDoors;
	
	public Car(String make,String model,int year,int numberOfDoors)
	{
		super(make,model,year);
		this.numberOfDoors = numberOfDoors;
	}
	public void displayDetails()
	{
		super.displayDetails();
		System.out.println("Number of Doors is : "+numberOfDoors);
	}
}
class Bike extends Vehicle
{
	String type;
	
	public Bike(String make,String model,int year,String type)
	{
		super(make,model,year);
		this.type = type;
	}
	public void displayDetilas()
	{
		super.displayDetails();
		System.out.println("Bike type is : "+type);
	}
	
}

public class VehicleDemo
{

	public static void main(String[] args)
	{
		Car c1 = new Car("BMW","B7",2021,4);
		System.out.println("Car Details ");
		c1.displayDetails();
		
		
		Bike b1 = new Bike("YAMAHA","MT-07",2020,"Sports");
		System.out.println("Bike Details ");
		b1.displayDetails();

	}

}
