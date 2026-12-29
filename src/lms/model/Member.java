package src.lms.model;

public class Member implements Comparable<Member>{
    private String memberId;
    private String name;
    private int borrowedCount;
    private int borrowingLimit;


    public Member(String memberId,String name,int borrowingLimit){
        setName(name);
        setMemberId(memberId);
        this.borrowedCount = 0;
        this.borrowingLimit = borrowingLimit;

    }

    public String getName() {
        return name;
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public void setBorrowedCount(int borrowedCount) {
        if(borrowedCount < 0 && borrowedCount < borrowingLimit) throw new IllegalArgumentException("Borrowed Count cant be negative");
        this.borrowedCount = borrowedCount;
    }

    public void setName(String name) {
        if(name.trim().isBlank()){
           throw new IllegalArgumentException("Name cant be null");
        }else{
            this.name = name;

        }
    }
    public void setMemberId(String id) {
        if(id.trim().isBlank()){
            throw new IllegalArgumentException("ID cant be null");
        }else{
            this.memberId = id;

        }
    }
    public void incrementBorrowedItem(){
        setBorrowedCount(this.borrowedCount+1);
    }

    @Override
    public int compareTo(Member member) {
        return Integer.compare(member.borrowedCount, this.borrowedCount);
    }

    public String toString() {
        return "Member{id='" + memberId + "', name='" + name + "', borrowedCount=" + borrowedCount + "}";
    }


}
