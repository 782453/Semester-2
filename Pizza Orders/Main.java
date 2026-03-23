// Assignment: 1
// Author: Lior Lazary
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        PizzaOrder a = new PizzaOrder("Moshe", "Avramov", "050-1234567");
        PizzaOrder b = new PizzaOrder("Neta", "Aharon", "053-0004789");
        PizzaOrder c = new PizzaOrder("Buli", "Bulbuli", "052-46769543");
        PizzaOrder d = new PizzaOrder("Lior", "Lazary", "054-5338212");
        PizzaOrder[] openOrders = {a, b, c, d};
        PizzaOrder[] inProgressOrders = new  PizzaOrder[4];
        PizzaOrderMain.callCustomerToOrder(openOrders, inProgressOrders);
        PizzaOrderMain.callCustomerToPickup(inProgressOrders);
    }
}