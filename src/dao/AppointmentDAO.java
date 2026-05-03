public class AppointmentDAO {

    private List<String> appointments = new ArrayList<>();

    public void bookAppointment(String slot) {
        appointments.add(slot);
    }

    public List<String> getAppointments() {
        return appointments;
    }
}