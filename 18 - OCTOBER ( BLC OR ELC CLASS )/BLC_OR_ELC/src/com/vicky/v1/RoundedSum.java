package com.vicky.v1;
//Program 4
public class RoundedSum {
     public static int sumOfRoundedValues(int a,int b,int c)
     {
    	 return  roundnearest(a)+ roundnearest(b)+ roundnearest(c);
     }
     
     public static int roundnearest(int no)
     {
    	 return ((no+5)/10)*10;
     }
	
}
