package karaoke.service;

import karaoke.model.Service;
import java.io.*;
import java.util.*;

public class ServiceService {
    private List<Service> services = new ArrayList<>();

    public void addService(Service s) {
        services.add(s);
    }

    public Service findById(String id) {
        for (Service s : services) {
            if (s.getId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    public boolean removeService(String id) {
        return services.removeIf(s -> s.getId().equalsIgnoreCase(id));
    }

    public List<Service> getAllServices() {
        return services;
    }

    public void loadFromFile() {
        File f = new File("services.txt");
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 4)
                    services.add(new Service(p[0], p[1], Double.parseDouble(p[2]), Integer.parseInt(p[3])));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("services.txt"))) {
            for (Service s : services) {
                pw.println(String.join(",", s.getId(), s.getName(),
                        String.valueOf(s.getPrice()), String.valueOf(s.getQuantity())));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
