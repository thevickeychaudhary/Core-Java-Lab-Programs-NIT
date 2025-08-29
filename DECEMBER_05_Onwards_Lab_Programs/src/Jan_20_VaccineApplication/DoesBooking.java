package Jan_20_VaccineApplication;

class DoseBooking {
    private boolean booked = false;

    // Method to book a dose
    public synchronized void bookDose() 
    {
        if (booked) 
        {
            throw new RuntimeException("Dose already booked.");
        }
        booked = true;
    }

    // Method to check if a dose is booked
    public boolean isDoseBooked() {
        return booked;
    }
}
