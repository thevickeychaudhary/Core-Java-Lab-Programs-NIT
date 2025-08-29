package lab_26_ExceptionHandling;
import java.util.*;
import java.lang.Exception;

public class ArrayException
{
   public static void main(String []args)
   {
	   //Scanner sc = new Scanner(System.in);
	   
	   int arr[] = {1,2,3};
	   
	   try
	   {
		   System.out.println("Array length is : "+arr[3]);
		   //throw new ArrayIndexOutOfBoundsException("Error"); // occured error manually 
	   }
	   catch(ArrayIndexOutOfBoundsException e)
	   {
		  // System.err.println(e);
		   System.out.println("An ArrayIndexOutOfBoundException Occured");
		   
		   System.out.println("Message : "+e.getMessage());
		   
		   System.out.println("String representation : "+e.toString());
		   
		   e.printStackTrace();
	   }
	   
   }
}
