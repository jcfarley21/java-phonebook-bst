public class Person implements Comparable<Person> {
    private String name;
    private String phoneNumber;

    public Person() {
        name = "";
        phoneNumber = "";
    }

    public Person(String name) {
        this.name = name;
    }

    public Person(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "NAME: (" + name + ") " + "-- PHONE NUMBER: " + "(" + phoneNumber.substring(0, 3) +
                ") " + phoneNumber.substring(3, 6) + " - " + phoneNumber.substring(6);
    }

    @Override
    public int compareTo(Person other) {
        return name.compareToIgnoreCase(other.name);
    }
}
