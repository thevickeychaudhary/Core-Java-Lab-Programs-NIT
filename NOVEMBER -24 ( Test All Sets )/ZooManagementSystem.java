
class  Animal 
{
	private String name;
	private int age;
	public Animal(String name,int age)
	{
		this.name=name;
		this.age=age;
	}
	public void makeSound()
	{
	  System.out.println("The animal makes a generic sound")	
	}
	public void displayInfo()
	{
	    System.out.println("Animal name = "+name);
		System.out.println(name+" age is = "+age);
	}
	
}
class Lion extends Animal
{
	private int maneLength;
	public Lion(String name,int age,int maneLength)
	{
		super(name,age);
		this.maneLength=maneLength;
	}
	public void makeSound()
	{
	  System.out.println("The lion roars loudly")	
	}
	public void displayManeLength()
	{
	    System.out.println("Animal name = "+name);
		
	}
	
}
class Elephant extends Animal
{
}

public static ZooManagementSystem
{
	public static void main(String []args)
	{
		
	}
}