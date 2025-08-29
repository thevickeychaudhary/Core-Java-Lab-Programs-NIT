package Jan_05_Exception_ShoppingAppliaction;

public class ReservationSystemDemo 
{
     public static void main(String args[])
     {
    	 ReservationSystem system =  new ReservationSystem(30);
         try {
             system.reserveSeat(1); // Valid reservation
             system.reserveSeat(1); // Invalid reservation (insufficient seats)
         } catch (SeatUnavailableException e) {
             System.out.println("Error: " + e.getMessage());
         }

         // Demonstrate reserveSeatUnchecked (unchecked exception handling)
         try {
             system.reserveSeatUnchecked(5); // Valid reservation
             system.reserveSeatUnchecked(5); // Invalid reservation (no seats left)
         } catch (InvalidReservationException e) {
             System.out.println("Error: " + e.getMessage());
         }
     

     }
}
