package Jan_05_Exception_ShoppingAppliaction;

public class ReservationSystem {
	private int availableSeats;

	public ReservationSystem(int availableSeats) {
		super();
		this.availableSeats = availableSeats;
	}

	public void reserveSeat(int numberOfSeats) throws SeatUnavailableException
	{
		if(numberOfSeats<=0) 
		{
			throw new SeatUnavailableException(" unavailability"); 
		}
		if(numberOfSeats>this.availableSeats)
		{
			throw new SeatUnavailableException(" insufficient sats");
		}
		  this.availableSeats = availableSeats- numberOfSeats;
		     System.out.println(numberOfSeats + " seats reserved successfully. Remaining seats: " + availableSeats);
	}
	
	public void reserveSeatUnchecked(int numberOfSeats) 
	{
	      if (availableSeats == 0) {
	            throw new InvalidReservationException("No seats available for reservation.");
	        }
	        try {
	            reserveSeat(numberOfSeats); // Reuse the checked exception logic
	        } catch (SeatUnavailableException e) 
	        {
	            throw new InvalidReservationException("Reservation failed: " + e.getMessage());
	        }
	    }
	}


