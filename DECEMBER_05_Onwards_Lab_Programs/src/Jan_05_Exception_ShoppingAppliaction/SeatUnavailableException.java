package Jan_05_Exception_ShoppingAppliaction;

@SuppressWarnings("serial")
public class SeatUnavailableException extends Exception
{
     public SeatUnavailableException(String msg)
     {
    	 super(msg);
     }
}
