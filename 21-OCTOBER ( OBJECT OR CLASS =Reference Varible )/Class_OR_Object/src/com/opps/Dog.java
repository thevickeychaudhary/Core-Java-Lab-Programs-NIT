/*
Program 01
----------
Write a Program on OOPs to define Dog class properties and behaviour.

properties :

name    : String
height  : double
age	: int

behaviour:

getDogInformation() : public void
             bark() : public void    
 */

package com.opps;

//BlC CLASS

public class Dog {
    
	String name;   // Instance Variable
	double height; // Instance Variable
	int age;       // Instance Variable
	
	public void getDogInformation()
	{
	    System.out.println("Name of dog is :"+name);
	    System.out.println("The height of dog is :"+height);
	    System.out.println("The age of dog is :"+age);
	}
	
	public void bark()
	{
		System.out.println("The dog "+name+" is barking when it see a stranger");
	}
}
