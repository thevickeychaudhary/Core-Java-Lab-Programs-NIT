package com.has_a_relation;

public class Car 
{
	private String brand;
	 private String model;
	 private int year ;
	 private Driver driver;
	 
	 public Car(String brand,String model,int year,Driver driver)
	 {
		 this.brand=brand;
		 this.model=model;
		 this.year=year;
		 this.driver=driver;
	 }
	 
	 public Car(Car c1)  // copy constructor
	 {
		 this.brand=c1.brand;
		 this.model=c1.model;
		 this.year=c1.year;
		 this.driver=c1.driver;
	 }
	 public void setBrand(String brand)
	 {
		 this.brand=brand;
	 }
	 public String getBrand()
	 {
		 return brand;
	 }
	 public void setModel(String model)
	 {
		 this.model=model;
	 }
	 public String getModel()
	 {
		 return model;
	 }
	 public void setYear(int year)
	 {
		 this.year=year;
	 }
	 public int getName()
	 {
	     return year;
	 }
	 public void setDriver(Driver driver)
	 {
		 this.driver=driver;
	 }
	 public Driver getDriver()
	 {
		 return driver;
	 }
	

	@Override
	public String toString() {
		return "Car [brand=" + brand + ", model=" + model + ", year=" + year + ", driver=" + driver + "]";
	}
	 
	 

}
