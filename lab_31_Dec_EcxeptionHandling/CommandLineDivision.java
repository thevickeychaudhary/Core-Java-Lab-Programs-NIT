package lab_31_Dec_EcxeptionHandling;


public class CommandLineDivision
{
   public static void main(String args[])
   {
	  
	  
	  try
	  {
		  int a = Integer.parseInt(args[0]); 
		  int b = Integer.parseInt(args[1]); 
		  
		 try
		 {
			int res = a/b; 
			System.out.println("Division result : "+res);
		 }
		 catch(ArithmeticException e)
		 {
			 System.out.println(e);
		 }
	  }
	  catch(IllegalArgumentException e )
	  {
		  System.out.println(e);
	  }
	  finally
	  {
		  System.out.println("Division Operation completed.");  
	  }
   }
}
