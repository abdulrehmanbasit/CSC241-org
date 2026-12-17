/**
 * Person is an abstract class. It holds data common to any person.
 * It cannot be instantiated directly: you must create a subclass (e.g. Driver).
 */
public abstract class Person {

    // Encapsulation: attributes are private
    private String name;
    private String phone;

    // Constructor
    public Person(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Abstract method: every subclass MUST provide its own version
    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + ": " + name + " (" + phone + ")";
    }
}