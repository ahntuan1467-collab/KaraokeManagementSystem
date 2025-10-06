package karaoke.service;

import karaoke.model.Customer;
import java.io.*;
import java.util.*;

public class CustomerService {
    private List<Customer> customers = new ArrayList<>();

    public void addCustomer(Customer c) {
        customers.add(c);
    }

    public Customer findById(String id) {
        for (Customer c : customers) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    public boolean removeCustomer(String id) {
        return customers.removeIf(c -> c.getId().equalsIgnoreCase(id));
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }

    // --- Đọc dữ liệu từ file ---
    public void loadFromFile() {
        File f = new File("customers.txt");
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length >= 6) {
                    customers.add(new Customer(
                            p[0], p[1], p[2], p[3],
                            Double.parseDouble(p[4]),
                            p.length > 5 ? p[5] : ""
                    ));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // --- Ghi dữ liệu ra file ---
    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("customers.txt"))) {
            for (Customer c : customers) {
                pw.println(c.toFileString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
