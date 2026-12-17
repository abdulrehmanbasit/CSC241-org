/**
 * Trackable is an interface (a contract).
 * Any class that can be tracked must implement these methods.
 */
public interface Trackable {

    void updateLocation(String newLocation);

    void updateStatus(String newStatus);

    String getLocation();

    String getStatus();
}