package lab_26_ExceptionHandling;


public class IllegalExceptionDemo 
{
	public static void main(String args[])
	{
		System.out.println("Calling throwIllegalException from main method:");
		throwIllegalException();
	}
	
   
	 

static void throwIllegalException( ) 
{ 
		try
		{ 
			throw new IllegalStateException("MyException"); 
		}
		catch(IllegalStateException objA)
		{
			System.out.println("caught:" +objA); 
		}
	    

}
}