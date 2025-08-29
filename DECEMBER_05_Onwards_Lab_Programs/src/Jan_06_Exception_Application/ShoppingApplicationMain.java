package Jan_06_Exception_Application;

public class ShoppingApplicationMain {

	public static void main(String[] args)
	{
   
    Product p1 = new Product(1, "Laptop", 50000, 10);
    Product p2 = new Product(2, "Smartphone", 20000, 5);
    Product p3 = new Product(3, "Headphones", 1500, 20);

    ShoppingCart cart = new ShoppingCart(10);

    try {
       
        cart.addToCart(p1, 2); 
        cart.addToCart(p2, 3);
        cart.addToCart(p3, 1); 
        
        System.out.println("Total price of items in the cart: " + cart.calculateTotal());

    } catch (InsufficientQuantityException e) {
        System.out.println("Error: " + e.getMessage());
    } catch (InvalidProductException e) {
        System.out.println("Error: " + e.getMessage());
    }
   }
}
