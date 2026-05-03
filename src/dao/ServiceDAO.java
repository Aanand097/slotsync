import java.util.*;

public class ServiceDAO {
    private List<Service> services = new ArrayList<>();

    public void addService(Service s) {
        services.add(s);
    }

    public List<Service> getAllServices() {
        return services;
    }
}