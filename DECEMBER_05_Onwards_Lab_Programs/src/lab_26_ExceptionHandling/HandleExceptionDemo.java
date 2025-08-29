package lab_26_ExceptionHandling;

public class HandleExceptionDemo 
{
	public static void handleExceptions(String a)
	{
		
		
		try 
		{
			
			System.out.println("Length of the input string : "+a.length());
			int num = Integer.parseInt(a);	
			System.out.println("Converted number :"+num);
			
			
		     a.toLowerCase();
		     
        } catch (NumberFormatException e) 
		
		{
            System.out.println("NumberFormatException: Invalid input, not a number.");
            e.printStackTrace();
        } 
		catch (NullPointerException e)
		{
            System.out.println("NullPointerException: Attempted to operate on a null object.");
            e.printStackTrace();
        }
	}
}
