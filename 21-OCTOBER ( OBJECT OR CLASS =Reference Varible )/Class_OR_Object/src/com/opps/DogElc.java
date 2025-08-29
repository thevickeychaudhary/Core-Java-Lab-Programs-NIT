package com.opps;

// ELC class
public class DogElc {

	public static void main(String[] args) {
		
		 Dog d = new Dog();
		 
		 d.name = "Tommy";
		 d.height = 2.5;
		 d.age = 5;
		 
		 //CALLING BEHAVIOUR
		 
		 d.getDogInformation();
		 d.bark();
		 
         System.out.println("---------------------------------------");
		 
         Dog c = new Dog();
		 
		 c.name = "Chiku";
		 c.height = 3.5;
		 c.age = 6;
		 
		 c.getDogInformation();
		 c.bark();
	}

}
