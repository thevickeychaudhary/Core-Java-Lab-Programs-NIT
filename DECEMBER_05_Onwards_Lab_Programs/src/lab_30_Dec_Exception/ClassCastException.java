package lab_30_Dec_Exception;

class ClassCastDemo
{
	public static void m1()
	{
		Object arr[] = {"Hello",123,"Java"};
		
	for( Object obj : arr )
	{
		try
		{
			
			      String str = (String) obj;
			      System.out.println(obj);	
			
		}
		catch(Exception e)
		{
			System.err.print(e);
		}
	  }
	}
}

public class ClassCastException
{
    public static void main(String args[])
    {
    	ClassCastDemo.m1();
    }
}
