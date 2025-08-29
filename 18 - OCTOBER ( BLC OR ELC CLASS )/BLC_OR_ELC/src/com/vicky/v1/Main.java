package com.vicky.v1;

      // 	ELC CLASS ( EXCUTABLE CLASS
public class Main {

	public static void main(String[] args) {
		//Program 1
		int sum = TwoDigitsSum.getSumofDigits(34);
		System.out.println("The sum is "+sum) ;
               
        
		// Program 2
		int difference = TwoDigitsDifference.getDiffOfDigits(38);
		System.out.println("The diffrence of given digits is : "+difference);
        
		
		//Program 3
		int mul = NextMultipleOfHundred.getNextMultipleOfHundred(100);
		System.out.println("The next multiple hundred of the number is :"+mul);
		
		//Program 4
		int roundsum = RoundedSum.sumOfRoundedValues(23,24,21);
		System.out.print(roundsum);
	}

}
