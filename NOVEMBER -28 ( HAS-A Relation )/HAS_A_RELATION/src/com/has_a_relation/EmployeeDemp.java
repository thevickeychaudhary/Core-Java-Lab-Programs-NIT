package com.has_a_relation;

public class EmployeeDemp {

	public static void main(String[] args)
	{
	 	
        Address address = new Address("Mansrovar","Jaipur","Rajasthan");
		Employee e1 = new Employee(112,"Vicky Chaudhary",address);
		
		System.out.println(e1);
     
	}

}
