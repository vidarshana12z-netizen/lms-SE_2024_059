package PACKAGE_NAME.lms.model;

public class DVD extends Libaryitem {
    private int durationMinutes;
    public DVD(String id, String title, int durationMinutes) {
       super(id,title);
       setDurationMinutes(durationMinutes);
    }


    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void Streaming(){
        System.out.println("Streaming \""+getTitle()+"\" ("+getDurationMinutes()+" min)...");
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double calculateLateFee(int daysLate) {

        return daysLate * 25.0;
    }
}
