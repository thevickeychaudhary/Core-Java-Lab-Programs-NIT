package Jan_05_Exception_ShoppingAppliaction;

@SuppressWarnings("serial")
class InvalidItemException extends Exception
{
	  public InvalidItemException(String msg)
	  {
		  super(msg);
	  }
}

@SuppressWarnings("serial")
class OutOfStockException extends RuntimeException
{
	public OutOfStockException (String msg)
	{
		super(msg);
	}
}

public class ShoppingCartMain
{

	public static void main(String[] args) throws InvalidItemException 
	{
		ShoppingCart c = new ShoppingCart(100);
		System.out.println("Main method start :");
		c.addItem(10);
		c.addItemUnchecked(50);
		

	}

}
