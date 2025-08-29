package lab_31_Dec_EcxeptionHandling;


class ArrayStoreExample
{
	public static void storeObjects()
	{
		Object	strings[] = new String[5];
		strings[0]="Hello";
		strings[1]="Java";
		strings[2]=123;
		
	}
}

public class ArrayExceptionDemo
{

	public static void main(String[] args) 
	{
	
		
		try
		{		
			ArrayStoreExample.storeObjects();
			System.out.println("Object Store SuccessFully");
		}
		catch(Exception e)
		{
			System.err.println("ArrayStoreException caught: Incompatible type: java.lang.Integer cannot be stored in an array of java.lang.String");
			System.out.println(e.getMessage());
		}
	}

}
