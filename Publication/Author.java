public class Author {
    String name;
    String email;
    public Author(String name, String email) {
        this.name = name;
        this.email = email;
    }
    /**
     *
     * the following functions are for getting and setting different parameters
     */
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    @Override
    public String toString() {
        return "by " + this.name + " at " + this.email;
    }
}
