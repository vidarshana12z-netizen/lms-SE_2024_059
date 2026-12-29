package src.lms.model;

public class Book extends Libaryitem implements  Reservable{
    private String author;
    private  boolean isReserved;
    private Member reservedMember;


    public Book(String id, String title, String author) {
        super(id,title);
        setAuthor(author);
        isReserved = false;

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

    @Override
    public void reserve(Member m) {
        reservedMember = m;
        isReserved = true;
    }

    @Override
    public void cancelReservation() {
        reservedMember = null;
        isReserved = false;
    }

    @Override
    public boolean isReserved() {
        return isReserved;
    }
}

