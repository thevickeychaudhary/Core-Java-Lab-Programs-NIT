package Feb_11_Comprable_Interface;

import java.util.ArrayList;
import java.util.Collections;

public class CustomerMain
{

	public static void main(String[] args) 
	{
		ArrayList<Customer> cust = new ArrayList<>();
		
		cust.add( new Customer (110,"Vicky",47000.00));
		cust.add( new Customer (101,"Gaurav",49000.00));
		cust.add( new Customer (90,"Aryan",15000.00));
		
		cust.forEach(System.out::println);
		
		System.out.println("Sorted Data based on the Name :");
		
		Collections.sort(cust,(p1,p2)->p1.custName().compareTo(p2.custName()));
		
		cust.forEach(System.out::println);
	}

}
