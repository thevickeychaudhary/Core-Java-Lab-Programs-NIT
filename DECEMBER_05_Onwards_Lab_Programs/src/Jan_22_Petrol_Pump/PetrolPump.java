package Jan_22_Petrol_Pump;

public class PetrolPump 
{
     public synchronized void refillCar(String carName)
     {
    	  try 
    	  {
    		 System.out.println(carName+" Start refiling ");
    		 
    		 Thread.sleep(3000);
    		 
    		 System.out.println(carName+" Complete refiling ");
    	  }
    	  catch(InterruptedException e)
    	  {
    		  System.out.println(carName+" refiling interrupted ");
    	  }
    	 
     }
     
     
}
