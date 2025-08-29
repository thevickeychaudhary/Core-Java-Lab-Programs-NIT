package Feb_06_Collections;

import java.util.ArrayList;
import java.util.List;

// Activity class
class Activity {
    private String name;
    private String schedule;

    // Constructor
    public Activity(String name, String schedule) {
        this.name = name;
        this.schedule = schedule;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getSchedule() {
        return schedule;
    }

    // Override toString() method
    @Override
    public String toString() {
        return "- " + name + " (" + schedule + ")";
    }
}

// Destination class
class Destination {
    private String name;
    private List<Activity> activities;

    // Constructor
    public Destination(String name) {
        this.name = name;
        this.activities = new ArrayList<>();
    }

    // Method to add an activity
    public void addActivity(Activity activity) {
        activities.add(activity);
    }

    // Method to get the list of activities
    public List<Activity> getActivities() {
        return activities;
    }

    // Override toString() method
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("Destination: " + name + "\n");
        for (Activity activity : activities) {
            result.append(activity.toString()).append("\n");
        }
        return result.toString();
    }
}

// ItineraryPlanner class
class ItineraryPlanner {
    private List<Destination> destinations;

    // Constructor
    public ItineraryPlanner() {
        this.destinations = new ArrayList<>();
    }

    // Method to add a destination
    public void addDestination(Destination destination) {
        destinations.add(destination);
    }

    // Method to get the list of destinations
    public List<Destination> getDestinations() {
        return destinations;
    }

    // Method to display the itinerary
    public void displayItinerary() {
        for (Destination destination : destinations) {
            System.out.println(destination);
        }
    }
}

// Main class
public class TravelItineraryPlanner {
    public static void main(String[] args) {
        // Create an instance of ItineraryPlanner
        ItineraryPlanner planner = new ItineraryPlanner();

        // Create Destination objects
        Destination paris = new Destination("Paris");
        Destination london = new Destination("London");

        // Add activities to Paris
        paris.addActivity(new Activity("Visit Eiffel Tower", "Morning"));
        paris.addActivity(new Activity("Louvre Museum", "Afternoon"));

        // Add activities to London
        london.addActivity(new Activity("British Museum", "Morning"));
        london.addActivity(new Activity("London Eye", "Afternoon"));

        // Add destinations to the itinerary planner
        planner.addDestination(paris);
        planner.addDestination(london);

        // Display the itinerary
        planner.displayItinerary();
    }
}