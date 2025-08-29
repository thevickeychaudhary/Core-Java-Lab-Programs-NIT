package com.has_a_relation;

public class CarTest
{

	public static void main(String[] args)
	{
		   Driver driver1 = new Driver("John", 30);
           Car car1 = new Car("Hyundai", "Creta", 2020, driver1);
          // System.out.println(car1);
           Car car2 = new Car(car1);
            
           Driver driver2 = new Driver("Logan", 35);
           car1.setDriver(driver2);
           System.out.println(car2);
           System.out.println(car1);
           


	}

}
