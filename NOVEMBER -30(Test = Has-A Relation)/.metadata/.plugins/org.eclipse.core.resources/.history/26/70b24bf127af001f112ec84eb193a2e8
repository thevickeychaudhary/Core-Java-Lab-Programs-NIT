package set_a.has_a_relation;

class Engine
{
	String type;
	
	public Engine(String type)
	{
	   this.type=type;
	}
	public void startEngine()
	{
		System.out.println("Engine of type " + type +" is starting...");
	}
}
class Car
{
	String brand;
	String model;
	Engine engine;
	
	public Car(String brand,String model,Engine engine)
	{
		this.brand=brand;
		this.model=model;
		this.engine=engine;
	}
	
	public void displayDetails()
	{
		System.out.println("Car Brand: " + brand + " Model: " + model );
	}
	
	public void startCar()
	{
		System.out.println("Starting the car...");
		engine.startEngine();
		
	}
	
}

public class CarDemo 
{
  public static void main (String []args)
  {
	  Engine engine = new Engine("GT");
	  
	  
	  Car car = new Car("Honda","i20",engine);
	  
	  car.displayDetails();
	  car.startCar();
	 
   }
}
