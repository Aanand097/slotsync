import java.util.ArrayList;
import java.util.List;

public class ServiceDAO {

    private List<Service> services = new ArrayList<>();

    public void addService(Service s) {
        services.add(s);
    }

    public List<Service> getAllServices() {
        return services;
    }

    public void deleteService(int id) {
        services.removeIf(s -> s.getId() == id);
    }
}