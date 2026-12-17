/**
 * BusException is our own exception class.
 * It carries a user-friendly message that the GUI shows in the Error popup.
 */
public class BusException extends Exception {

    public BusException(String message) {
        super(message);
    }
}