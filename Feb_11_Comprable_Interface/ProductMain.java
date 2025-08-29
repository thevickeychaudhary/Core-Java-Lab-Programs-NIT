package Feb_11_Comprable_Interface;

import java.util.ArrayList;
import java.util.Collections;

public class ProductMain {

	public static void main(String[] args) 
	{
		ArrayList<Product1> prod = new ArrayList<>();
		
		prod.add(new Product1(111,"LG",8000.00));
		prod.add(new Product1(333,"Smasung",9000.00));
		prod.add(new Product1(222,"Nokia",10000.00));
		
		 
        System.out.println("-----Original Data-----");
        prod.forEach(System.out::println);
        
        Collections.sort(prod);

        System.out.println("----Data After sorting on th id-----");
        prod.forEach(System.out::println);
		

	}

}
