package Feb_05_Collection;

import java.util.ArrayList;

public class CabCustomerService {
    private ArrayList<CabCustomer> customers = new ArrayList<>();

    // Add a customer to the list
    public void addCabCustomer(CabCustomer customer) {
        customers.add(customer);
    }

    // Check if the customer is new
    public boolean isFirstCustomer(CabCustomer customer) {
        for (CabCustomer existingCustomer : customers) {
            if (existingCustomer.getPhone().equals(customer.getPhone())) {
                return false; // Existing customer
            }
        }
        return true; // New customer
    }

    // Calculate the bill based on rules
    public double calculateBill(CabCustomer customer) {
        if (isFirstCustomer(customer)) {
            return 0; // New customer
        } else if (customer.getDistance() <= 4) {
            return 80; // Distance <= 4 km
        } else {
            return 80 + (customer.getDistance() - 4) * 6; // Distance > 4 km
        }
    }

    // Print the bill in the required format
    public void printBill(CabCustomer customer) {
        double bill = calculateBill(customer);
        System.out.println(customer.getCustomerName() + " Please pay your bill of Rs." + bill);
    }
}