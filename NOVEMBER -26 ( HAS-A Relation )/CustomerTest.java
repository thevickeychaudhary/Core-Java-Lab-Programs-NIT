
class Order
{
	private String orderId;
	private String productName;
	
	
    public Order(String orderId, String productName)
	{
		if(Integer.parseInt(orderId)<=0)
		{
			System.out.println("Error Invlaid Input ");
		
		}
		else
		{	
	    this.orderId=orderId;
		this.productName=productName;
		}
	}
	public String getOrderId()
	{
		return "orderId";
	}
	public String getProductName()
	{
		return "productName";
	}
	@Override
    public String toString()
	{
	   return "Order [Order-Id : "+orderId+",Product Name :"+productName+"]";	
	}	
}

class Customer
{
	private String name;
	private String email;
	private Order order;
	
	public Customer(String name,String email,Order order)
	{
	   	this.name=name;
		this.email=email;
		this.order=order;
	}
	@Override
	public String toString()
	{
		return "Customer [Name : "+name+",Email-Id : "+email+",Order = "+order+"]";
	}
	
}

public class CustomerTest
{
	public static void main(String args[])
	{
		Order order = new Order("66", "Laptop");
        Customer customer = new Customer("James", "James@example.com", order);
        System.out.println(customer);
		
	}
}