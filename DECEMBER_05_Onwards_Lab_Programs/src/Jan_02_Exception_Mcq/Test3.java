package Jan_02_Exception_Mcq;

public class Test3 
{
	public static void main (String[] args)
	{
		int a=20;
		for(int i=0;i<a;i++) 
		{
		   try
		   {
		     System.out.println(a/i);  
		   }
		   catch(RuntimeException e)
		   {
			   System.out.println(e);
		   }
//		   finally 
//		   {
//			  System.out.println("finally block executed");   
//		   }
	   }
   }
}