/**
 * Driver is a Person who drives a bus.
 * Demonstrates inheritance, constructor overloading and method overriding.
 */
public class Driver extends Person {

    // Constructor 1: name and phone
    public Driver(String name, String phone) {
        super(name, phone);   // call the Person constructor
    }

    // Constructor 2 (overloaded): name only, phone unknown
    public Driver(String name) {
        super(name, "N/A");
    }

    // Overriding the abstract method from Person
    @Override
    public String getRole() {
        return "Driver";
    }

    // Overriding toString() to give a shorter output
    @Override
    public String toString() {
        return "Driver " + getName();
    }
}