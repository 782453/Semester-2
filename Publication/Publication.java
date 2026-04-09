public class Publication {
    private String title;
    private String publication;
    private int qty;
    private final int id;
    private static int nextIdD = 10; //static variable that is going to change to each object
    public Publication(String title, String publication, int qty) {
        this.title = title;
        this.publication = publication;
        this.qty = qty;
        this.id = nextIdD++; // first object is 10, second 11 and so on
    }

    /**
     *
     * the following functions are for getting and setting different parameters
     */
    public String getTitle() {
        return title;
    }
    public String getPublication() {
        return publication;
    }
    public int getQty() {
        return qty;
    }
    public int getId() { //the id is final so we won't need to set it
        return id;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setPublication(String publication) {
        this.publication = publication;
    }
    public void setQty(int qty) {
        this.qty = qty;
    }
    @Override
    public String toString() {
       return "\n published by " + this.publication;
    }
}
