package PACKAGE_NAME.lms.model;

public class Book extends Libaryitem {
    private String author;


    public Book(String id, String title, String author) {
        super(id,title);
        setAuthor(author);

    }

    public void setAuthor(String Author){
        this.author = Author;
    }

    public String getAuthor() {
        return author;
    }

    public double calculateLateFee(int i) {

        return 0;
    }
    // TODO: getAuthor()
    // TODO: setAuthor(String author) - reject null/blank with
    // IllegalArgumentException("Author cannot be blank")


    @Override
    public String toString() {

        String s = super.toString();

        return "book"+s;
    }
}

