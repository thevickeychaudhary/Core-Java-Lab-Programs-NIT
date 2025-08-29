package Feb_12_Collections;

import java.util.TreeSet;

public class ProductMain 
{
     public static void main(String args[])
     {
    	 TreeSet<Product> prod = new TreeSet<>((s1,s2)->s1.pid().compareTo(s2.pid()));
    	 
    	 prod.add(new Product(110,"Vikas"));
    	 prod.add(new Product(90,"Zuber"));
    	 prod.add(new Product(200,"Aryan"));
    	 
    	 System.out.println("Ascending  Data Based on Id :");
    	 prod.forEach(System.out::println);
    	 
    	 
 TreeSet<Product> prod1 = new TreeSet<>((s1,s2)->s2.pid().compareTo(s1.pid()));
    	 
    	 prod1.add(new Product(110,"Vikas"));
    	 prod1.add(new Product(90,"Zuber"));
    	 prod1.add(new Product(200,"Aryan"));
    	 
    	 System.out.println("Descending  Data based on Id: ");
    	 prod1.forEach(System.out::println);
    	 
TreeSet<Product> prod2 = new TreeSet<>((s1,s2)->s2.pname().compareTo(s1.pname()));
    	 
    	 prod2.add(new Product(110,"Vikas"));
    	 prod2.add(new Product(90,"Zuber"));
    	 prod2.add(new Product(200,"Aryan"));
    	 
    	 System.out.println("Descending  Data based on Name: ");
    	 prod2.forEach(System.out::println);
    	 
TreeSet<Product> prod3 = new TreeSet<>((s1,s2)->s1.pname().compareTo(s2.pname()));
    	 
    	 prod3.add(new Product(110,"Vikas"));
    	 prod3.add(new Product(90,"Zuber"));
    	 prod3.add(new Product(200,"Aryan"));
    	 
    	 System.out.println("Ascending  Data based on Name: ");
    	 prod3.forEach(System.out::println);
    	 
    	 
    	 
     }}
