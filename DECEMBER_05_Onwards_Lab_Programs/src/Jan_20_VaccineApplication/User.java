package Jan_20_VaccineApplication;

public class User {
    private String name;
    private VaccineEligibility eligibility;
    private DoseBooking doseBooking;

    // Constructor
    public User(String name, int age, boolean hasHealthCondition) {
        this.name = name;
        this.eligibility = new VaccineEligibility(age, hasHealthCondition);
        this.doseBooking = new DoseBooking();
    }

    // Method to check eligibility
    public boolean isEligible() {
        return eligibility.isEligible();
    }

    // Method to book a dose
    public void bookDose() {
        if (!isEligible()) {
            throw new RuntimeException(name + " is not eligible for the vaccine.");
        }
        doseBooking.bookDose();
        System.out.println("Dose booked successfully for " + name);
    }

    // Method to check if a dose is booked
    public boolean isDoseBooked() {
        return doseBooking.isDoseBooked();
    }
}