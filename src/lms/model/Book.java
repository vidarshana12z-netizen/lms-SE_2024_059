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

        return super.calculateLateFee(i);
    }


    @Override
    public String toString() {

        String s = super.toString();

        return "book"+s;
    }
}

