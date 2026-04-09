public class Encyclopedia extends Publication {
    private int volume;
    private String editor;
    public Encyclopedia(String title, String publication, int qty, String editor, int volume) {
        super(title, publication, qty);
        this.volume = volume;
        if(editor.isEmpty()) this.editor = "unknown"; //checks if we get an editor
        else this.editor = editor;
    }
    /**
     *
     * the following functions are for getting and setting different parameters
     */
    public int getVolume() {
        return volume;
    }
    public String getEditor() {
        return editor;
    }
    public void setVolume(int volume) {
        this.volume = volume;
    }
    public void setEditor(String editor) {
        this.editor = editor;
    }
    @Override
    public String toString() {
        return this.getId() + "-Encyclopedia " + this.getTitle() + " vol. " + this.volume + "" + super.toString() +
                " edited by " + this.editor;
    }
}
