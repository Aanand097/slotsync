import java.time.LocalTime;
import java.util.*;

public class MainTest {

    public static void main(String[] args) {

        // Service
        ServiceDAO serviceDAO = new ServiceDAO();
        serviceDAO.addService(new Service(1, "Haircut", 500));

        // Slot generate
        List<String> slots = SlotGenerator.generateSlots(
                LocalTime.of(9,0),
                LocalTime.of(12,0),
                30
        );

        // Appointment
        AppointmentDAO appointmentDAO = new AppointmentDAO();

        appointmentDAO.bookAppointment(slots.get(0));
        appointmentDAO.assignEmployee(slots.get(0), 101);

        // Remove booked
        slots.removeAll(appointmentDAO.viewAppointments());

        // Show
        System.out.println("Available Slots:");
        for (String s : slots) {
            System.out.println(s);
        }

        // Cancel test
        appointmentDAO.cancelAppointment(slots.get(1));
    }
}