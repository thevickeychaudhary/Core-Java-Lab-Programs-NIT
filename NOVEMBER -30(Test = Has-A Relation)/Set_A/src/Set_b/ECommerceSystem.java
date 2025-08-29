package Set_b;

class Product
{
	String name;
	double price;
	
	public Product(String name,double price)
	{
		this.name=name;
		this.price=price;
	}
	public void displayDetails()
	{
		System.out.println("Product Name: "+name+"Price: $"+price);
	}
}

class Electronics extends Product
{
	String brand;
	public Electronics(String name, double price,String brand)
	{
		super(name, price);
		this.brand=brand;
	}
	
	public void showBrand()
	{
		super.displayDetails();
		System.out.println("This electronic product is by brand : "+brand);
	}
	
}

class Clothing extends Product
{
	String size;
	

	public Clothing(String name, double price,String size)
	{
		super(name, price);
		this.size=size;
	}
	public void showSize()
	{
		super.displayDetails();
		System.out.println("The size of this clothing item is size : "+size);
	}

}	


public class ECommerceSystem 
{

	public static void main(String[] args)
	{
		Electronics el = new Electronics("kettle",200,"pieogn");
		el.showBrand();
		
	   Clothing cloth =  new Clothing("nike",150,"M")  ;
	   cloth.showSize();
	}

}
