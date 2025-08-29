package com.vicky.v1;
//Program 3
public class NextMultipleOfHundred {

	   public static int getNextMultipleOfHundred(int x)
	   {
		 if(x%100==0)
		 {
			 return x;
		 }
		   int y = x/100;  
		   y=y+1;
		 return y*100;
	   }
	   
}
