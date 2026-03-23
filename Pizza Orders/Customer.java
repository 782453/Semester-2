// Assignment: 1
// Author: Lior Lazary
public class Customer {
    private String firstName;
    private String lastName;
    private String phoneNumber;

    /**
     * parameters from user builder
     */
    public Customer(String firstName, String lastName, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
    }
    /**
     * copying builder
     */
    public Customer(Customer other) {
        this.firstName = other.firstName;
        this.lastName = other.lastName;
        this.phoneNumber = other.phoneNumber;
    }
    /**
     * the following functions are for getting and setting the variables values
     */
    public String getFirstName() {
        return this.firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getLastName() {
        return this.lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getPhoneNumber() {
        return this.phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    /**
     * returning customer details
     */
    @Override
    public String toString() {
        return "Customer Details: \nName: " + this.firstName + " " + this.lastName + ", Phone: " + this.phoneNumber;
    }
}
