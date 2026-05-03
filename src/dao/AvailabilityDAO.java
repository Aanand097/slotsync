import java.util.*;

public class AvailabilityDAO {
    private List<Availability> list = new ArrayList<>();

    public void addAvailability(Availability a) {
        list.add(a);
    }

    public List<Availability> getAll() {
        return list;
    }

    public void deleteAvailability(int empId) {
        list.removeIf(a -> a.getEmployeeId() == empId);
    }
}