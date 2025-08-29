package Lab_10_Dec_AbstractClass;


abstract class Car
{
    String brand;
	String model;
	int mileage;
	int top_speed;
	int yearsOfManufacturing;
	
	public Car()
	{
		super();
	}
	public String carBrand()
	{
		return brand;
		
	}
	public String carmodel()
	{
		return model;
	}
	public int carMileage()
	{
		return mileage;
	}
	public int carTopSpeed()
	{
		return top_speed;
		
	}
	public int carYear()
	{
		return yearsOfManufacturing;
	}
	
	public abstract void display();   // abstract 
}

class Test extends Car
{
	@Override
	public void display() 
	{
		System.out.println("Brand name = "+carBrand());
		System.out.println("model name = "+carmodel());
		System.out.println("Car mileage = "+carMileage());
		System.out.println("Top Speed = "+carTopSpeed());
		System.out.println("Car Year = "+carYear());
		
		
	}
	
}
public class CarDemo {

	public static void main(String[] args) 
	{
		Test test = new Test();
		test.brand="BMW";
		test.model="b-20";
		test.mileage=20;
		test.top_speed=200;
		test.yearsOfManufacturing=2020;
		test.display();

	}

}
