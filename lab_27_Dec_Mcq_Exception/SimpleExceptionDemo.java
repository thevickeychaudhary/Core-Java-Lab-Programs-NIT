package lab_27_Dec_Mcq_Exception;

import java.util.*;
public class SimpleExceptionDemo
{
     public static void main (String args[])
     {
    	 Scanner sc = new Scanner(System.in);
    	 
    	 try
    	 {
    		System.out.println("Enter a number : ");
    		int a = sc.nextInt();
    		System.out.println("Enter b number : ");
    		int b = sc.nextInt();
    		System.out.println("Try block executed");
    		
    	 }
    	 catch(InputMismatchException e)
    	 {
    		 System.err.println("Catch block executed");
    		 System.out.println("Message :"+e.getMessage());
    		 
    		 System.out.println(e.toString());
    		 e.printStackTrace();
    	 }
     }
}
