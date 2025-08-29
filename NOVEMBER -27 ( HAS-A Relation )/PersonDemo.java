
class Address
{
	private String street;
	private String city;
	
	public Address (String street,String city)
	{
		this.street=street;
		this.city=city;
	}
	public String getStreet()
	{
		return "street";
	}
	public String getCity()
	{
		return "city";
	}
	@Override
    public String toString()
	{
		return "Address = [Street name : "+street+",City name : "+city+"]";
	}
}

class Person
{
	private String name;
	private Address address;
	
	public Person(String name,Address address)
	{
		this.name=name;
		this.address=address;
	}
	
	@Override
    public String toString()
	{
		return "Person = [Person name : "+name+","+address+"]";
	}
}

public class PersonDemo
{
	public static void main(String[]args)
	{
		 Address address = new Address("123", "Springfield");
         Person person = new Person("John Doe", address);
         System.out.println(person);
	}
}
