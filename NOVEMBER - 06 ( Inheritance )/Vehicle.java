class Vehicles
{
	String brand;
	int year;
	
	void start()
	{
		System.out.println("The Vehicle is Starting.");
		//System.out.println("Car model is :"+Model);
		
	}
}

class Car extends Vehicles
{
	String Model;
	void displayCarDetails(String brand , int year,String Model)
	{
		System.out.println(brand + " " +year+ " " +Model);
	}
}

class Vehicle
{
	public static void main ( String args[])
	{
		Car c = new Car();
		c.start();
		c.displayCarDetails("Swift",2024,"i20");
	}
}