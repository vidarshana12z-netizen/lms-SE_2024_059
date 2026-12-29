package src.lms.model;

public class Magazine extends Libaryitem {
    private int issueNumber;


    public Magazine(String id, String title, int issueNumber) {
        super(id,title);
        setIssueNumber(issueNumber);

    }

    public void setIssueNumber(int issueNumber){
        this.issueNumber =issueNumber;
    }

    public int getAuthor() {
        return issueNumber;
    }

    public double calculateLateFee(int i) {

        return super.calculateLateFee(i);
    }


    @Override
    public String toString() {

        String s = super.toString();

        return "Magazine"+s;
    }
}

