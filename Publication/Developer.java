public class Developer extends Employee {
    private String progLang;
    public Developer(String name, double salary, String progLang) {
        super(name, salary); // father class builder
        this.progLang = progLang;
    }
    /**
     *
     * the following functions are for getting and setting different parameters
     */
    public String getProgLang() {
        return progLang;
    }
    public void setProgLang(String progLang) {
        this.progLang = progLang;
    }
    /**
     *
     * checking if ids equals with super equals and if the progLang is equals
     *
     */
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj) && this.progLang == ((Developer) obj).progLang;
    }
    @Override
    public String toString() {
        return "Developer [" + super.toString() + ", Language=" + this.progLang + "]";

    }
}
