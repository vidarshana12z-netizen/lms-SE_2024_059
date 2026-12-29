package PACKAGE_NAME.lms.model;

public class Student  extends  Member{
    private static final int Limit = 3;

    public Student(String memberId, String name) {
        super(memberId, name,Limit);
    }
}
