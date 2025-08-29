/*
 Program 01:
-----------
Write a Program on OOPs to define Product class properties and behaviour.

properties :
productId : int
productName : String
productPrice : double

Initialize these properties with the help of Methods using Scanner class not by using Object reference.

behavior:
setProductData() : public void
getProductInfo() : public void
 */



package com.opps;

import java.util.Scanner;

public class Product
{   
	

    String productName;      // instance variable
    int productId;           //----------------
    double productPrice;    // ---------------
    
    
    public void setProductData()
    {
         Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the Product Name :");
		productName = sc.nextLine();
		System.out.print("Enter the Product Id :");
		productId = sc.nextInt();
		System.out.print("Enter the Product Price :");
		productPrice = sc.nextDouble();
		  
    	
    }
    
    public void getProductInfo()
    {
    	System.out.println("Mobile name is "+productName);    	
    	System.out.println("Mobile id is :"+productId);   
    	System.out.println("Mobile price is :"+productPrice);   
    }
}
