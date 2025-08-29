package lab_26_ExceptionHandling;
import java.util.*;

public class SimpleExceptionDemo1
{
     public static void main(String args[])
     {
    	 Scanner sc =  new Scanner(System.in);
    	
  	      
           
           try
           {
        	 
        	   System.out.println("Eneter your first number : ");
         	   int a = sc.nextInt();
         	   System.out.println("Enter your second number : ");
               int b = sc.nextInt();
        	   int result = a/b;
        	   System.out.println("try block executed" +result);
           }
           catch(Exception e)
           {
        	  // System.err.println(e);
        	   System.out.println("An InputMismatchException Occurred ");
        	   
        	   System.out.println("Message : "+e.getMessage());
        	 
        	   System.out.println("String represenatation : "+e.toString());
        	   
        	   System.out.println("Stack Trace");
        	   e.printStackTrace();
        	  
           }
     }

}