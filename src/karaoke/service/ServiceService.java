package karaoke.service;

import karaoke.model.Service;
import java.util.ArrayList;
import java.util.List;

public class ServiceService {
    private List<Service> services = new ArrayList<>();

    public void addService(Service service) {
        services.add(service);
    }

    public List<Service> getAllServices() {
        return services;
    }

    public Service findById(String id) {
        return services.stream().filter(s -> s.getId().equals(id)).findFirst().orElse(null);
    }
}
