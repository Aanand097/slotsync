import java.util.*;

public class ServiceDAO {
    private List<Service> services = new ArrayList<>();

    public void addService(Service s) {
        services.add(s);
    }

    public List<Service> getAllServices() {
        return services;
    }

    public void updateService(int id, String newName) {
        for (Service s : services) {
            if (s.getId() == id) {
                // simple update
                services.set(services.indexOf(s), new Service(id, newName, 0));
            }
        }
    }

    public void deleteService(int id) {
        services.removeIf(s -> s.getId() == id);
    }
}