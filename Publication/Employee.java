public class Employee {
    private static int numEMP = 0; //static variable that is going to change to each object
    private final int id;
    private String name;
    private double salary;
    public Employee(String name, double salary) {
    this.id = numEMP++; // first object is 0, second 1 and so on
    this.name = name;
    this.salary = salary;
    }
    /**
     *
     * the following functions are for getting and setting different parameters
     */
    public int getId() { //the id is final so we won't need to set it
        return id;
    }
    public String getName() {
        return name;
    }
    public double getSalary() {
        return salary;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    /**
     * checking if the ids are equals
     */
    @Override
    public boolean equals(Object obj) {
        return this.id == ((Employee) obj).id;
    }
    @Override
    public String toString() {
        return "ID=" + this.id + ", Name=" + this.name + ", Salary=" + this.salary;
    }
}
