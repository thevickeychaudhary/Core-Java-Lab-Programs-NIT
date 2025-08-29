package Jan_01_ExceptionHandling;
import java.lang.Exception;import java.security.PublicKey;

@SuppressWarnings("serial")
class CarStoppedException extends Exception
{
   
  public CarStoppedException()
  {
	  
  }

   public CarStoppedException(String stop)
    {
    	super(stop);
    }
}

@SuppressWarnings("serial")
class CarPunctureException extends Exception 
{
    

	public CarPunctureException(String puncture)
	{
		 super(puncture);
	}
}

@SuppressWarnings("serial")
class  CarHeatException extends Exception
{
	public CarHeatException()
	{
		
	}
	public CarHeatException(String heat)
	{
		super(heat);
	}
}

class CarTest
{
	public static void stop(String s) throws CarStoppedException
	{
	     if(s=="stop")	
	     {
	    	 throw new CarStoppedException("Car is stop");
	     }
	     else 
	     {
	    	 System.out.println("Car not stall");
	     }
	}
	
	public static void puncture(String p) throws CarPunctureException
	{
		if(p=="puncture")
		{
			throw new CarPunctureException("Car is punctured");
		}
		else
		{
			System.out.println("Car not stall");
		}
	}
	public static void carHeat(int temp) throws CarHeatException
	{
		if(temp>50)
		{
			throw new CarHeatException("Car is Heating more than 50 degree");		
	    }
	    else
	    {
	  	     System.out.println("Car not stall");
	    }
     }

}

public class CarTestDemo 
{
     public static void main(String args[])
     {
    	 try 
    	 {
			CarTest.stop("stop");
			CarTest.puncture("puncture");
			CarTest.carHeat(60);
		} 
    	 
    	 catch (CarStoppedException e)
    	 {
			System.out.println(e);
			
		 }
    	 catch (CarPunctureException e)
    	 {
    		 System.out.println(e);
			
			
		 }
    	 catch (CarHeatException e) 
    	 {
	    
    		 System.out.println(e);
		
		}
    	 
     }
}
