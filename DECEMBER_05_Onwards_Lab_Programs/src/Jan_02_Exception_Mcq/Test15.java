package Jan_02_Exception_Mcq;

import java.io.IOException;

class NITs
{
	static void nit() throws IOException  
	{
		throw new IOException("Input Output Exception");
	}
}

public class Test15
{
	public static void main(String[] args) 
	{		
			
			
			try {
				NITs.nit();	
			}
			catch(Exception e)
			{
				System.out.println(e);
			}
	}
} 