package lab_26_ExceptionHandling;
import java.util.*;
public class NumberFormatExceptionDemo 
{
	
    public static void main(String []args)
    {
    	System.out.println(" Main Method executed ");
    	Scanner sc = new Scanner(System.in);
    	System.out.println("Enter a string to convert to an integer: ");
    	String a = sc.nextLine();
    	
    	if (a.equalsIgnoreCase("null")) {
            a = null;
        }
    	HandleExceptionDemo.handleExceptions(a);
    	
    }
}
