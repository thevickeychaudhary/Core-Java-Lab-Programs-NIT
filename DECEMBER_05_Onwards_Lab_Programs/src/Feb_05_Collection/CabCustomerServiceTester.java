package Feb_05_Collection;

public class CabCustomerServiceTester {
    public static void main(String[] args) {
        // Create CabCustomerService object
        CabCustomerService service = new CabCustomerService();

        // Create CabCustomer objects
        CabCustomer customer1 = new CabCustomer(1, "John", "LocationA", "LocationB", 5, "1234567890");
        CabCustomer customer2 = new CabCustomer(2, "Smith", "LocationC", "LocationD", 3, "9876543210");
        CabCustomer customer3 = new CabCustomer(3, "Alice", "LocationE", "LocationF", 6, "1234567890"); // Same phone as customer1

        // Add customers to the service
        service.addCabCustomer(customer1);
        service.addCabCustomer(customer2);
        service.addCabCustomer(customer3);

        // Print bills
        service.printBill(customer1); // John (Existing customer, distance 5 km)
        service.printBill(customer2); // Smith (New customer, distance 3 km)
        service.printBill(customer3); // Alice (Existing customer, distance 6 km)
    }
}