public class Block {
    //CREATE ONE BLOCK IN SCHEDULE (CLASS, CLUB, ETC)
    private String label;
    private String type;

    public Block(String label, String type) {
        this.label = label;
        this.type = type;
    }

    public String getLabel() {
        return label;
    }

    public String getType() {
        return type;
    }
}
