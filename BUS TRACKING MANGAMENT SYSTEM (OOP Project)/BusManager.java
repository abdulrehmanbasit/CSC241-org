import java.util.ArrayList;

/**
 * BusManager keeps all buses in an ArrayList and does the validation.
 * It knows nothing about JavaFX.
 */
public class BusManager {

    private ArrayList<Bus> buses;          // Association: manager has many buses
    private FileHandler fileHandler;

    public BusManager() {
        buses = new ArrayList<Bus>();
        fileHandler = new FileHandler();
    }

    // Load saved buses from buses.txt (called once when the app starts)
    public void loadFromFile() throws BusException {
        buses = fileHandler.loadBuses();
    }

    // ---------- ADD (method overloading: two versions of addBus) ----------

    // Version 1: receives raw text from the GUI, validates it, builds the objects
    public void addBus(String regNumber, String driverName, String phone,
                       String route, String location, String status) throws BusException {

        checkNotEmpty(regNumber, "Bus registration number");
        checkNotEmpty(driverName, "Driver name");
        checkNotEmpty(phone, "Driver phone number");
        checkNotEmpty(route, "Route");
        checkNotEmpty(location, "Current location");
        checkNotEmpty(status, "Bus status");

        regNumber = regNumber.trim().toUpperCase();
        driverName = driverName.trim();
        phone = phone.trim();

        // Registration number must look like ABC-123
        if (!regNumber.matches("[A-Z]{2,3}-[0-9]{1,4}")) {
            throw new BusException("Invalid registration number. Use a format like ABC-123.");
        }

        // Driver name: letters, spaces and dots only
        if (!driverName.matches("[A-Za-z .]+")) {
            throw new BusException("Invalid information: driver name must contain letters only.");
        }

        checkPhone(phone);

        if (!Bus.isValidStatus(status)) {
            throw new BusException("Invalid status. Choose On Time, Delayed or Arrived.");
        }

        Driver driver = new Driver(driverName, phone);
        Bus bus = new Bus(regNumber, driver, route.trim(), location.trim(), status);
        addBus(bus);
    }

    // Version 2: receives a ready-made Bus object
    public void addBus(Bus bus) throws BusException {
        for (Bus b : buses) {
            if (b.getRegNumber().equalsIgnoreCase(bus.getRegNumber())) {
                throw new BusException("Bus " + bus.getRegNumber() + " is already registered.");
            }
        }
        buses.add(bus);

        try {
            fileHandler.saveBuses(buses);
        } catch (BusException e) {
            buses.remove(bus);   // undo, because the save failed
            throw e;
        }
    }

    // ---------- SEARCH ----------
    public Bus searchBus(String regNumber) throws BusException {
        checkNotEmpty(regNumber, "Bus registration number");

        for (Bus bus : buses) {
            if (bus.getRegNumber().equalsIgnoreCase(regNumber.trim())) {
                return bus;
            }
        }
        throw new BusException("Bus not found: " + regNumber.trim());
    }

    // ---------- UPDATE (method overloading: two versions of updateBus) ----------

    // Version 1: update location only
    public void updateBus(String regNumber, String newLocation) throws BusException {
        Bus bus = searchBus(regNumber);
        try {
            bus.updateLocation(newLocation);
        } catch (IllegalArgumentException e) {
            throw new BusException(e.getMessage());
        }
        fileHandler.saveBuses(buses);
    }

    // Version 2: update location and status together
    public void updateBus(String regNumber, String newLocation, String newStatus)
            throws BusException {
        Bus bus = searchBus(regNumber);
        try {
            bus.updateLocation(newLocation);
            bus.updateStatus(newStatus);
        } catch (IllegalArgumentException e) {
            throw new BusException(e.getMessage());
        }
        fileHandler.saveBuses(buses);
    }

    // Update status only
    public void updateStatus(String regNumber, String newStatus) throws BusException {
        Bus bus = searchBus(regNumber);
        try {
            bus.updateStatus(newStatus);
        } catch (IllegalArgumentException e) {
            throw new BusException(e.getMessage());
        }
        fileHandler.saveBuses(buses);
    }

    public ArrayList<Bus> getAllBuses() {
        return buses;
    }

    // ---------- Helper validation methods ----------
    private void checkNotEmpty(String value, String fieldName) throws BusException {
        if (value == null || value.trim().isEmpty()) {
            throw new BusException(fieldName + " cannot be empty.");
        }
    }

    // Phone: exactly 11 digits (e.g. 03001234567)
    private void checkPhone(String phone) throws BusException {
        if (phone.length() != 11) {
            throw new BusException("Phone number must have exactly 11 digits.");
        }
        try {
            Long.parseLong(phone);   // fails if there are letters
        } catch (NumberFormatException e) {
            throw new BusException("Phone number must contain digits only.");
        }
        if (phone.startsWith("+") || phone.startsWith("-")) {
            throw new BusException("Phone number must contain digits only.");
        }
    }
}