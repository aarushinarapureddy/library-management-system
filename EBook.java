public class EBook extends Book {
    private double fileSizeMB;

    public EBook(String title, String author, double fileSizeMB) {
        super(title, author);
        this.fileSizeMB = fileSizeMB;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " - " + fileSizeMB + "MB file";
    }
}
