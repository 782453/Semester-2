// Assignment: 1
// Author: Lior Lazary
import java.util.Arrays;
import java.util.Scanner;
public class PizzaOrderMain {
    /**
     *
     * Creating a random number array
     */
    public static int[] randomArr(int size) {
        int[] arr = new int[size];
        Arrays.fill(arr, -1);
        int temp;
        boolean flag = false;
        for (int i = 0; i < size; i++) {
            flag = false;
            temp = (int) (Math.random() * size); //the numbers are 1-size
            for (int j = 0; j < size; j++) {
                if (arr[j] == temp) {
                    flag = true;
                    break;
                }
            }
            if (!flag) {
                arr[i] = temp;
            }else i--;
        }
        return arr;
    }

    /**
     *
     * calling a random customer to order his pizzas
     */
    public static void callCustomerToOrder(PizzaOrder[] openOrder, PizzaOrder[] inProgressOrders) {
        int[] randomOrderNumbers = randomArr(openOrder.length); //generating the random sequence
        int amount;
        Scanner input = new Scanner(System.in);
        for (int i = 0; i < openOrder.length; i++) {
                if(i>0) System.out.println();
                System.out.print("Enter number of pizzas for " + openOrder[randomOrderNumbers[i]].getFirstName() + ": ");
                amount = input.nextInt();
                openOrder[randomOrderNumbers[i]].order(amount); //ordering the pizzas for each customer
                System.out.println("\n"+openOrder[randomOrderNumbers[i]]);
                inProgressOrders[i] = openOrder[randomOrderNumbers[i]]; // moving ready orders to inProgressOrders[] array
        }
    }

    /**
     *
     * calling a random customer with ready order to pick up his pizzas
     */
    public static void callCustomerToPickup(PizzaOrder[] inProgressOrders) {
        int[] randomOrderNumbers = randomArr(inProgressOrders.length); //generating the random sequence
        System.out.println();
        for (int i = 0; i < randomOrderNumbers.length; i++) {
            inProgressOrders[randomOrderNumbers[i]].setReady(true); //setting the isReady variable to true
            System.out.println(inProgressOrders[randomOrderNumbers[i]].getFirstName() + ", your order is ready! Please come and collect it.\n"); //calling a random customer to pick up
        }
    }
}
