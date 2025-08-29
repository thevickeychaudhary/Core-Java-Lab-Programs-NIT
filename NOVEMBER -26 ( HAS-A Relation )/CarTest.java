

class Engine
{
	private String model;
	
	public Engine(String model)
	{
		this.model=model;
	}
	public String getModel()
	{
		return "model";
	}
	@Override
	public String toString()
	{
		return "Engine[model="+model+"]"; 
	}
}

class Car
{
	private String make;
	private String model;
	private Engine engine;
	
    public Car(String make, String model, Engine engine) 
	{
	  this.make=make;
	  this.model=model;
	  this.engine=engine;
	
	}
	@Override public String toString()
	{
		return "Car [make="+make+",model="+model+",engine="+engine+"]";
	}
} 

public class CarTest
{
	public static void main(String []args)
	{
		 Engine engine = new Engine("V6 Hybrid");
         Car car = new Car("Hyundai", "Camry", engine);
         System.out.println(car);
	}
}

