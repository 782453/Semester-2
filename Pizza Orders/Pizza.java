// Assignment: 1
// Author: Lior Lazary
public class Pizza {
    private int size;
    private boolean cheese;
    private boolean olive;
    private boolean onion;
    /**
     * default builder
     */
    public Pizza() {
        size = 0;
        cheese = false;
        olive = false;
        onion = false;
    }
    /**
     * gets parameters from the user
     */
    public Pizza(int size, boolean cheese, boolean olive, boolean onion) {
        this.size = size;
        this.cheese = cheese;
        this.olive = olive;
        this.onion = onion;
    }
    /**
     * copying builder
     */
    public Pizza(Pizza other) {
        this.size = other.size;
        this.cheese = other.cheese;
        this.olive = other.olive;
        this.onion = other.onion;
    }

    /**
     * the following functions are for getting and setting the variables values
     */
    public int getSize() {
        return this.size;
    }
    public void setSize(int size) {
        this.size = size;
    }
    public boolean isCheese() {
        return this.cheese;
    }
    public void setCheese(boolean cheese) {
        this.cheese = cheese;
    }
    public boolean isOnion() {
        return this.onion;
    }
    public void setOnion(boolean onion) {
        this.onion = onion;
    }
    public boolean isOlive() {
        return this.olive;
    }
    public void setOlive(boolean olive) {
        this.olive = olive;
    }

    /**
     *
     * calculating the cost of the pizza
     */
    public int calcCost() {
        int cost = 0;
        int[] piSizes = {35 ,45 ,60};
        int[] piExtras = {6, 7, 9};
        cost += piSizes[this.size];
        if (this.cheese) cost += piExtras[this.size];
        if (this.olive) cost += piExtras[this.size];
        if (this.onion) cost += piExtras[this.size];
        return cost;
    }

    /**
     *
     * returning the pizza details as a string, using if statements and \n to move to the next line
     */
    @Override
    public String toString() {
        String[] sizes = {"Small","Medium","Large"};
        return "Pizza Details:\nSize: "+sizes[this.size]+"\nExtra Cheese: "+((this.cheese)?"Yes":"No")+", Olives: "
                +((this.olive)?"Yes":"No")+", Onion: "+((this.onion)?"Yes":"No")+"\nPrice: "+ this.calcCost();
    }
}
