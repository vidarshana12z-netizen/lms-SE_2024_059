package PACKAGE_NAME.lms.model;

public class Staff extends  Member{
    private static final int Limit = 10;

    public Staff(String memberId, String name) {
        super(memberId, name,Limit);
    }
}
