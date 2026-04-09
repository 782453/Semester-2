public class Manager extends Employee{
    private String department;
    public Manager(String name, double salary, String department) {
        super(name, salary); // father class builder
        this.department = department;
    }
    /**
     *
     * the following functions are for getting and setting different parameters
     */
    public String getDivision() {
        return department;
    }
    public void setDivision(String division) {
        this.department = division;
    }
    /**
     *
     * checking if ids equals with super equals and if the progLang is equals
     *
     */
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj) && this.department == ((Manager) obj).department;
    }
    @Override
    public String toString() {
        return "Manager [" + super.toString() + ", Department=" + this.department + "]";    }
}
