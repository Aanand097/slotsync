import java.util.*;

public class AppointmentDAO {
    private List<String> bookedSlots = new ArrayList<>();

    public void book(String slot) {
        bookedSlots.add(slot);
    }

    public List<String> getBooked() {
        return bookedSlots;
    }
}