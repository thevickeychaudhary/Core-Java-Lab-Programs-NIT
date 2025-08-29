/*
 Program 02
----------
Write a Program on OOPs to define Fan class properties and behaviour.

properties :

name    : String
coil    : String
wings	: int

behaviour:

switchOn()  : public void
switchOff() : public void  
 */

package com.program2;

public class FanBlc {
      
	String name;
	String coil;
	int wings;
	
	public void switchOff()
	{
		System.out.println("The fan company name is :"+name);
		System.out.println("The fan's coil material name :"+coil);
		System.out.println("The fan have :"+wings +" wings");
		
	}
	public void switchOn()
	{
		System.out.println(name+" company fans are very well");
	}
}
