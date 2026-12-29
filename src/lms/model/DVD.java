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

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double calculateLateFee(int daysLate) {
        // TODO: DVDs cost 25.0 per day late
        return daysLate * 25.0;
    }
}
