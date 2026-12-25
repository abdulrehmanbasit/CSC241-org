public interface Trackable {

    void updateLocation(String newLocation);

    void updateStatus(String newStatus);

    String getLocation();

    String getStatus();
}