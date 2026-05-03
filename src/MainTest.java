import java.time.LocalTime;
import java.util.*;

public class MainTest {

    public static void main(String[] args) {

        // 1. Service
        ServiceDAO serviceDAO = new ServiceDAO();
        serviceDAO.addService(new Service(1, "Haircut", 500));

        System.out.println("Services:");
        for (Service s : serviceDAO.getAllServices()) {
            System.out.println(s.getName());
        }

        // 2. Slot generation
        List<String> slots = SlotGenerator.generateSlots(
                LocalTime.of(9,0),
                LocalTime.of(12,0),
                30
        );

        // 3. Appointment booking
        AppointmentDAO appointmentDAO = new AppointmentDAO();
        appointmentDAO.book(slots.get(0)); // book first slot

        // 4. Remove booked slots
        slots.removeAll(appointmentDAO.getBooked());

        // 5. Show available slots
        System.out.println("\nAvailable Slots:");
        for (String s : slots) {
            System.out.println(s);
        }
    }
}