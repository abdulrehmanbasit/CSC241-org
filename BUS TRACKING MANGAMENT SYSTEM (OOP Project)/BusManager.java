import java.util.ArrayList;

public class BusManager {

    private ArrayList<Bus> buses;          
    private FileHandler fileHandler;

    public BusManager() {
        buses = new ArrayList<Bus>();
        fileHandler = new FileHandler();
    }

    public void loadFromFile() throws BusException {
        buses = fileHandler.loadBuses();
    }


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

        if (!regNumber.matches("[A-Z]{2,3}-[0-9]{1,4}")) {
            throw new BusException("Invalid registration number. Use a format like ABC-123.");
        }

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
            buses.remove(bus);   
            throw e;
        }
    }

    public Bus searchBus(String regNumber) throws BusException {
        checkNotEmpty(regNumber, "Bus registration number");

        for (Bus bus : buses) {
            if (bus.getRegNumber().equalsIgnoreCase(regNumber.trim())) {
                return bus;
            }
        }
        throw new BusException("Bus not found: " + regNumber.trim());
    }


    public void updateBus(String regNumber, String newLocation) throws BusException {
        Bus bus = searchBus(regNumber);
        try {
            bus.updateLocation(newLocation);
        } catch (IllegalArgumentException e) {
            throw new BusException(e.getMessage());
        }
        fileHandler.saveBuses(buses);
    }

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

    private void checkNotEmpty(String value, String fieldName) throws BusException {
        if (value == null || value.trim().isEmpty()) {
            throw new BusException(fieldName + " cannot be empty.");
        }
    }

    private void checkPhone(String phone) throws BusException {
        if (phone.length() != 11) {
            throw new BusException("Phone number must have exactly 11 digits.");
        }
        try {
            Long.parseLong(phone);   
        } catch (NumberFormatException e) {
            throw new BusException("Phone number must contain digits only.");
        }
        if (phone.startsWith("+") || phone.startsWith("-")) {
            throw new BusException("Phone number must contain digits only.");
        }
    }
}