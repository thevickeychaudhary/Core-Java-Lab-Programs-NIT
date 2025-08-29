package Set_b;

class Owner
{
	String name;
	int age;
	
	public Owner(String name,int age)
	{
		this.name=name;
		this.age=age;
	}
	
	
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		this.age = age;
	}


	@Override
	public String toString() {
		return "Owner [name=" + name + ", age=" + age + "]";
	}
}
class Product1
{
	String brand;
	String model;
	int releaseYear;
	Owner owner;

public Product1(String brand,String model,int releaseYear,Owner owner)
{
	this.brand=brand;
	this.model=model;
	this.releaseYear=releaseYear;
	this.owner=owner;
}
public Product1(Product1 p)
{    this.brand=p.brand;
     this.model=p.model;
     this.releaseYear=p.releaseYear;
     this.owner=p.owner;
	
}


public String getBrand() {
	return brand;
}


public void setBrand(String brand) {
	this.brand = brand;
}


public String getModel() {
	return model;
}


public void setModel(String model) {
	this.model = model;
}


public int getReleaseYear() {
	return releaseYear;
}


public void setReleaseYear(int releaseYear) {
	this.releaseYear = releaseYear;
}


public Owner getOwner() {
	return owner;
}


public void setOwner(Owner owner) {
	this.owner = owner;
}
public void changeOwner(Owner newOwner)
{
	 setOwner(newOwner);
}


@Override
public String toString()
{
	return "Product [brand=" + brand + ", model=" + model + ", releaseYear=" + releaseYear + ", owner=" + owner + "]";
}

}
public class OwnerDemo 
{

	public static void main(String[] args)
	{
	  Owner owner = new Owner("Ganesh",30);
		 
	   Product1 prod1 = new Product1("Vivo","A20",2020,owner);
	   
	   Product1 prod2 = new Product1(prod1); // copy data 
	   
	   Owner owner2 =  new Owner("Vicky",23);
	   
	   prod1.changeOwner(owner2);
	   
	   System.out.println("Copy Owner data : ");
	   System.out.println(prod2);
	   System.out.println("Origunal data after changing owner :");
	   System.out.println(prod1);
	   
	   
	   
	   

	}

}
