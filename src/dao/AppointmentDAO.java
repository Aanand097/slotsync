import java.util.*;

public class AppointmentDAO {
    private List<String> bookedSlots = new ArrayList<>();

    public void bookAppointment(String slot) {
        bookedSlots.add(slot);
    }

    public void cancelAppointment(String slot) {
        bookedSlots.remove(slot);
    }

    public List<String> viewAppointments() {
        return bookedSlots;
    }

    public void assignEmployee(String slot, int employeeId) {
        System.out.println("Assigned employee " + employeeId + " to " + slot);
    }
}