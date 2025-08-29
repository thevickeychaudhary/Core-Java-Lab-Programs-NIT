package Jan_05_Exception_ShoppingAppliaction;

@SuppressWarnings("serial")
public class InvalidReservationException extends RuntimeException
{
   public InvalidReservationException(String msg)
   {
	   super(msg);
   }
}
