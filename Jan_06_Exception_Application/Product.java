package Jan_06_Exception_Application;

public class Product 
{
     int id;
     String name;
     double price;
     int quantity;
	public Product(int id, String name, double price, int quantity) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}
	
	public void decreaseQuantity(int amount) throws InsufficientQuantityException
	{
		if(amount>quantity)
		{
			throw new InsufficientQuantityException("Quantity not available");
		}
		this.quantity=quantity-amount;
	}

	public double getPrice() {
	
		return this.price;
	}
	
}
