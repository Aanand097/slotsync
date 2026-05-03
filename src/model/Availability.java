public class Availability {
    private int employeeId;
    private String start;
    private String end;

    public Availability(int employeeId, String start, String end) {
        this.employeeId = employeeId;
        this.start = start;
        this.end = end;
    }

    public String getStart() { return start; }
    public String getEnd() { return end; }
}