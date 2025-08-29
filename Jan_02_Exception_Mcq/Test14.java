package Jan_02_Exception_Mcq;

import java.io.IOException;

class NIT
{
	static void nit() throws IOException  
	{
		throw new IOException("IOException");
	}
}
public class Test14  {
	
	public static void main(String[] args) 
	{
		try 
		{
			NIT.nit();
		} catch (IOException e)
		{
			System.out.println("Exception in catch");
		}
		System.out.println("Executed");
	}
}