package com.method_overloading;

public class CalculatorDemo {

	public static void main(String[] args) 
	{
		Calculator1 op = new Calculator1();
		
		System.out.println(op.add(4, 5));
		System.out.println(op.add(-4.5, 5.5));
		System.out.println(op.multiply(-4, 5));
		System.out.println(op.multiply(4.6, 5.7));

	}

}
