package karaoke.service;

import karaoke.model.Service;
import java.util.ArrayList;
import java.util.List;

public class ServiceService {
    private List<Service> serviceList = new ArrayList<>();

    public void addService(Service service) {
        serviceList.add(service);
    }

    public void displayAllServices() {
        System.out.println("\n--- DANH SÁCH DỊCH VỤ ---");
        for (Service s : serviceList) {
            System.out.println(s);
        }
    }

    public double getTotalServicePrice() {
        double total = 0;
        for (Service s : serviceList) {
            total += s.getPrice() * s.getQuantity();
        }
        return total;
    }

    public List<Service> getAllServices() {
        return serviceList;
    }
}
