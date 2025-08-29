package com.parameterVariable;

public class EmployeeDemo {

	public static void main(String[] args) {
		
		Employee e = new Employee();
		
		e.setEmployeeData("Vikcy", "Chaudhary", 125, 48000, 25);
		e.CalculateSalary();
		e.displayDetails();

	}

}
