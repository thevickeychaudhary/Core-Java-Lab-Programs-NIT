package Jan_02_Exception_Mcq;

public class Test18
{
	static void nit1() throws ArithmeticException
	{
		System.out.println("nit1");
		throw new ArithmeticException("Throws ArithmeticException nit1");
	}
    static void nit2() throws NullPointerException
    {
    	System.out.println ("nit2");
        throw new NullPointerException ("Throws NullPointerException nit2");
     }
     public static void main(String args[])
     {
    	 try
         {
    		 nit2();
         }
         catch (NullPointerException npe)
         {
        	 System.out.println (npe);
         }
         try
         {
        	 nit1();
         }
         catch(ArithmeticException ae)
         {
        	 System.out.println(ae);
         }
     }
}