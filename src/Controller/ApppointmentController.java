public class AppointmentController {

    private AppointmentDAO dao = new AppointmentDAO();

    public void book(String slot) {
        dao.bookAppointment(slot);
        System.out.println("Booked: " + slot);
    }

    public void cancel(String slot) {
        dao.cancelAppointment(slot);
        System.out.println("Cancelled: " + slot);
    }
}