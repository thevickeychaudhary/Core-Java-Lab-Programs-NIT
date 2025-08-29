package set_a.has_a_relation;

class User
{
	private String name;
	private int age;
	
	public User(String name,int age)
	{  
		if(age<=0) 
	  {
		System.out.println("Invalid Age");
		System.exit(0);
	  }
	else {
		this.name=name;
	}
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
		return "User [name=" + name + ", age=" + age + "]";
	}
	
	
}
class SmartPhone
{
	private String brand;
	private String model;
	private int releaseYear;
	private User user;
	
	public SmartPhone(String brand,String model, int releaseYear, User user)
	{
		this.brand=brand;
		this.model=model;
		if(releaseYear<=0) 
		  {
			System.out.println("Invalid release year");
			System.exit(0);
		  }
		else 
		{
			this.releaseYear=releaseYear;
		}
		
		this.user=user;	
	}
	public SmartPhone(SmartPhone s2)
	{
		this.brand=s2.brand;
		this.model=s2.model;
		this.releaseYear=s2.releaseYear;
		this.user=s2.user;	
	}
	public String getBrand() 
	{
		return brand;
	}
	public void setBrand(String brand) 
	{
		this.brand = brand;
	}
	public String getModel() 
	{
		return model;
	}
	public void setModel(String model) 
	{
		this.model = model;
	}
	public int getReleaseYear() {
		return releaseYear;
	}
	public void setReleaseYear(int releaseYear)
	{
		this.releaseYear = releaseYear;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) 
	{
		this.user = user;
	}

    public void changeUser(User newUser)
    {
	   setUser(newUser);
    }
	@Override
	public String toString() {
		return "SmartPhone [brand=" + brand + ", model=" + model + ", releaseYear=" + releaseYear + ", user=" + user
				+ "]";
	}
    
	
}
public class SmarrPhoneDemo
{
   public static void main (String []args)
   {
	   User user = new User ("Vicky Chaudhary",22);
	   
	   SmartPhone s1 = new SmartPhone("POCO","M6",2023,user);
	   
	   SmartPhone s2 = new SmartPhone(s1);
	   
	   User user1 = new User("Alice", 25);
	   
	   s1.changeUser(user1);
	   System.out.println("Copied Smartphone Details:");
	   System.out.println(s2); // copy data 
	   System.out.println("Original Smartphone Details:");
	   System.out.println(s1);// original but change user data
	   
	   
	   
	   
   }
}
