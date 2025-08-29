package lab_27_Dec_Mcq_Exception;

public class ArrayIndexOutOfBoundException 
{
   public static void main(String args[])
   {
	   try
	   {
		   int a[] = new int[2];
		   System.out.println(a[3]);
		   System.out.println("Try block executed ");
	   }
	   catch(ArrayIndexOutOfBoundsException e)
	   {
		   
		   System.out.println("Catch block executed");
		   System.err.println(e);
		   System.err.println("Message : "+e.getMessage());
		   System.err.println("String representation : "+e.toString());
		   
		   e.getStackTrace();
		   
		   
	   }
	  
	   System.out.println("Main method ended");
   }
}
