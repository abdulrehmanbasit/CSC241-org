public class Driver extends Person {

    public Driver(String name, String phone) {
        super(name, phone);   // call the Person constructor
    }

    public Driver(String name) {
        super(name, "N/A");
    }

    @Override
    public String getRole() {
        return "Driver";
    }

    @Override
    public String toString() {
        return "Driver " + getName();
    }
}