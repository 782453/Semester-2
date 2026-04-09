public class Book extends Publication {
    private Author author;
    private String editor;
    private int year;
    public Book(String title, String publication, int qty,  Author author, String editor, int year) {
        super(title, publication, qty);
        this.author = author;
        if(editor.isEmpty()) this.editor = "unknown"; //checks if editor is empty
        else this.editor = editor;
        this.year = year;
    }
    /**
     *
     * the following functions are for getting and setting different parameters
     */
    public Author getAuthor() {
        return author;
    }
    public String getEditor() {
        return editor;
    }
    public int getYear() {
        return year;
    }
    public void setAuthor(Author author) {
        this.author = author;
    }
    public void setEditor(String editor) {
        this.editor = editor;
    }
    public void setYear(int year) {
        this.year = year;
    }
    @Override
    public String toString() {
        return this.getId() + "-Book '" + this.getTitle() + "' " + this.getAuthor() + super.toString() +
                " edited by " + this.editor + " (" + this.year + ")";
    }
}
