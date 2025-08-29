package Jan_02_Exception_Mcq;

public class Test16 {
	static void nit(int a,int b) 
	{
		   System.out.println(10/a); 
		   int[] arr={25,54,22,141,22,141,22,35};
		   System.out.println(arr[b]);
	}
	public static void main (String[] args) 
	{
		try{
			nit(10, 0);
			nit(10, 15);
		    		    
    		}catch(ArithmeticException e)
		{
    		   System.out.println("can't divide by zero");
    		}catch(ArrayIndexOutOfBoundsException e){
    		   System.out.println("Out of bounds!");
    		}
		}
   }