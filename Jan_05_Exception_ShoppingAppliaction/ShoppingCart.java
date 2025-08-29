package Jan_05_Exception_ShoppingAppliaction;

public class ShoppingCart 
{
       private int availableItems ;

	public ShoppingCart(int availableItems) {
		super();
		this.availableItems = availableItems;
	}
	
	public void addItem(int quantity) throws InvalidItemException
	{
		if(this.availableItems<quantity)
		{
			throw new InvalidItemException("Inavlid quantity"); 
		}
		this.availableItems= availableItems-quantity;
		System.out.println("You add "+quantity+" in cart and availale item is "+availableItems );
		
	}
	
	public void addItemUnchecked(int quantity)
	{
		if(availableItems==0)
		{
			throw new OutOfStockException("Unable Stock");
			
		}
		
		try
		{
			addItem(quantity);	
			
		}
		catch(InvalidItemException e)
		{
			System.out.println(e);
		}
	}
}
