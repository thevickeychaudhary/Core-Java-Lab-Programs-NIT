
class Product
{
	protected String name;
	protected double price;
	
	public Product(String name,double price)
	{
		this.name=name;
		this.price=price;
	}
	
	public void displayInfo()
	{
		System.out.println("Product name = "+name);
		System.out.println("Product price = "+price); 
		
	}
	public int calculateTotalCost(int quantity)
	{
		int totalCost=(int)price*quantity;
		return totalCost;
	}
		
}
class  Electronics extends Product
{
	private String brand;
	
	public Electronics(String name,double price,String brand)
	{
		super(name,price);
		this.brand=brand;
	}
	public void  displayInfo()
	{
		super.displayInfo();
		System.out.println("Product brand = "+brand);
	}
} 

class Clothing extends Product
{
	private String size;
	
	public Clothing(String name,double price,String size)
	{
		super(name,price);
		this.size=size;
	}
	public void displayInfo()
	{
	 super.displayInfo();	
	 System.out.println("Product size = "+size);
	
	}
	
} 

public class OnlineShopping 
{
	public static void main(String []args)
	{
		Electronics e1 = new Electronics("Shirt",1000.00,"Netplay");
		e1.displayInfo();
		System.out.println("Total cost is = "+e1.calculateTotalCost(5));
		
		System.out.println("-----------------------");
		
		Clothing c1 = new Clothing("Lower",500.00,"L");
		c1.displayInfo();
	}
}