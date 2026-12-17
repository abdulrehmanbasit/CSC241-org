/**
 * Bus stores the data of one bus.
 * It implements Trackable and HAS A Driver (association).
 */
public class Bus implements Trackable {

    // Encapsulation: private attributes
    private String regNumber;
    private Driver driver;          // Association: a Bus has a Driver
    private String route;
    private String currentLocation;
    private String status;

    // Constructor 1: all details including status
    public Bus(String regNumber, Driver driver, String route,
               String currentLocation, String status) {
        this.regNumber = regNumber;
        this.driver = driver;
        this.route = route;
        this.currentLocation = currentLocation;
        setStatusChecked(status);
    }

    // Constructor 2 (overloaded): status is not given, so default is "On Time"
    public Bus(String regNumber, Driver driver, String route,
               String currentLocation) {
        this(regNumber, driver, route, currentLocation, "On Time");
    }

    // Helper: only these three statuses are allowed
    public static boolean isValidStatus(String status) {
        return status.equals("On Time")
            || status.equals("Delayed")
            || status.equals("Arrived");
    }

    // Private helper used by the constructor and updateStatus()
    private void setStatusChecked(String status) {
        if (status == null || !isValidStatus(status)) {
            throw new IllegalArgumentException(
                "Status must be On Time, Delayed or Arrived.");
        }
        this.status = status;
    }

    // ----- Methods required by the Trackable interface -----
    @Override
    public void updateLocation(String newLocation) {
        if (newLocation == null || newLocation.trim().isEmpty()) {
            throw new IllegalArgumentException("Location cannot be empty.");
        }
        this.currentLocation = newLocation.trim();
    }

    @Override
    public void updateStatus(String newStatus) {
        setStatusChecked(newStatus);
    }

    @Override
    public String getLocation() {
        return currentLocation;
    }

    @Override
    public String getStatus() {
        return status;
    }

    // ----- Getters and setters -----
    public String getRegNumber() {
        return regNumber;
    }

    public void setRegNumber(String regNumber) {
        this.regNumber = regNumber;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public String getRoute() {
        return route;
    }

    public void setRoute(String route) {
        this.route = route;
    }

    // Used by FileHandler in the next step: one line of text per bus
    public String toFileString() {
        return regNumber + "|" + driver.getName() + "|" + driver.getPhone()
             + "|" + route + "|" + currentLocation + "|" + status;
    }

    @Override
    public String toString() {
        return regNumber + " | " + driver.getName() + " | " + route
             + " | " + currentLocation + " | " + status;
    }
}