// Assignment: 1
// Author: Lior Lazary
import java.util.Scanner;
public class PizzaOrder {
    private Customer customer;
    private Pizza[]  pizzas;
    private boolean isOrdered;
    private boolean isReady;
    /**
     * default builder
     */
    public PizzaOrder(String firstName, String lastName, String phoneNumber) {
        this.customer = new Customer(firstName, lastName, phoneNumber);
        this.pizzas = null;
        this.isOrdered = false;
        this.isReady = false;
    }
    /**
     * copying builder
     */
    public PizzaOrder(PizzaOrder other) {
        this.customer = new Customer(other.customer); // creating a new customer with "other information"
        this.pizzas = new Pizza[other.pizzas.length]; // crating new pizzas based on the pizzas "other" created
        for (int i = 0; i < pizzas.length; i++) {
            this.pizzas[i] = new Pizza(other.pizzas[i]);
        }
        this.isOrdered = other.isOrdered;
        this.isReady = other.isReady;
    }
    /**
     * the following functions are for getting and setting the variables values
     */
    public String getFirstName() {
        return this.customer.getFirstName();
    }
    public void setFirstName(String firstName) {
        this.customer.setFirstName(firstName);
    }
    public String getLastName() {
        return this.customer.getLastName();
    }
    public void setLastName(String lastName) {
        this.customer.setLastName(lastName);
    }
    public String getPhoneNumber() {
        return this.customer.getPhoneNumber();
    }
    public void setPhoneNumber(String phoneNumber) {
        this.customer.setPhoneNumber(phoneNumber);
    }
    public  Pizza[] getPizzas() {
        return this.pizzas;
    }
    public void setPizzas(Pizza pizza, int i) {
        this.pizzas[i] = pizza;
    }
    public void setReady(boolean isReady) {
        this.isReady = isReady;
    }

    /**
     *
     * adding new pizzas to the arr pizzas[]
     */
    public void order(int amount) {
        this.pizzas = new Pizza[amount];
        Scanner input = new Scanner(System.in);
        int size = 0;
        boolean cheese = false;
        boolean olives = false;
        boolean onions = false;
        for (int i = 0; i < amount; i++) {
            System.out.println("Pizza #" + (i + 1) + ": ");
            System.out.print("Size (0=Small,1=Medium,2=Large): ");
            size = input.nextInt();
            System.out.print("Extra Cheese (true/false): ");
            cheese = input.nextBoolean();
            System.out.print("Olives (true/false): ");
            olives = input.nextBoolean();
            System.out.print("Onions (true/false): ");
            onions = input.nextBoolean();
            this.pizzas[i] = new Pizza(size, cheese, olives, onions);
        }
        this.isOrdered = true;
    }

    /**
     *
     * calculating total price with func calcCost() in the object Pizza
     */
    public int calcTotal() {
        int total = 0;
        for (int i = 0; i < this.pizzas.length; i++) {
            total += this.pizzas[i].calcCost();
        }
        return total;
    }

    /**
     *
     * using a loop to build a string containing all the pizzas in the arr pizzas[]
     * then returning full order information
     */
    @Override
    public String toString() {
        String details = "";
        for (int i = 0; i < this.pizzas.length; i++) {
            details += "Pizza #" + (i + 1) + ":\n" + this.pizzas[i].toString() + "\n";
        }
        return this.customer.toString() +"\n"+ details +"Total Price: "+ this.calcTotal();
    }
}
