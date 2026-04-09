public class Journal extends Publication {
    private int issueNumber;
    private int year;
    public Journal(String title, String publication, int qty, int issueNumber, int year) {
        super(title, publication, qty);
        this.issueNumber = issueNumber;
        this.year = year;
    }
    /**
     *
     * the following functions are for getting and setting different parameters
     */
    public int getIssueNumber() {
        return issueNumber;
    }
    public int getYear() {
        return year;
    }
    public void setIssueNumber(int issue) {
        this.issueNumber = issue;
    }
    public void setYear(int year) {
        this.year = year;
    }
    @Override
    public String toString() {
        return this.getId() + "-Journal " + this.getTitle() + " (" + this.issueNumber + ")" + super.toString() +
                " (" + this.year + ")";
    }
}
