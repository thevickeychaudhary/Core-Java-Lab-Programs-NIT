package Jan_06_Exception_Application;

public class ShoppingCart {
	private Product[] carItems;
	private int itemCount;
	

	public ShoppingCart(int capacity) {
		super();
		carItems = new Product[capacity];
		itemCount = 0;
	}
	
	 // Method to add a product to the cart
    public void addToCart(Product product, int quantity) throws InsufficientQuantityException, InvalidProductException {
        if (product == null) {
            throw new InvalidProductException("Product not found in inventory.");
        }
        if (itemCount >= carItems.length) {
            throw new InvalidProductException("Cart is full. Cannot add more products.");
        }
        product.decreaseQuantity(quantity); // Throws InsufficientQuantityException if quantity is insufficient
        carItems[itemCount++] = product;
        System.out.println("Added " + quantity + " of " + product.getPrice() + " to the cart.");
    }

    // Method to calculate the total price of items in the cart
    public double calculateTotal() {
        double total = 0.0;
        for (int i = 0; i < itemCount; i++) {
            total += carItems[i].getPrice();
        }
        return total;
    }
}


