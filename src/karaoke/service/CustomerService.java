package karaoke.service;

import karaoke.model.Customer;
import karaoke.util.FileUtil;

import java.util.*;
import java.util.stream.Collectors;

public class CustomerService {
    private final String FILE = "customers.txt";
    private List<Customer> customers = new ArrayList<>();

    public CustomerService() { load(); }

    public void load() {
        customers.clear();
        List<String> lines = FileUtil.readLines(FILE);
        for (String l : lines) {
            if (l.trim().isEmpty()) continue;
            customers.add(Customer.fromFileString(l));
        }
    }

    public void save() {
        List<String> lines = customers.stream().map(Customer::toFileString).collect(Collectors.toList());
        FileUtil.writeLines(FILE, lines);
    }

    public void add(Customer c) { customers.add(c); save(); }

    public boolean edit(String id, String name, String phone, String cardType, Double discount, String note) {
        for (Customer c : customers) {
            if (c.getId().equals(id)) {
                if (name != null) c.setName(name);
                if (phone != null) c.setPhone(phone);
                if (cardType != null) c.setCardType(cardType);
                if (discount != null) c.setDiscountPercent(discount);
                if (note != null) c.setNote(note);
                save(); return true;
            }
        }
        return false;
    }

    public boolean delete(String id) {
        boolean removed = customers.removeIf(c -> c.getId().equals(id));
        if (removed) save();
        return removed;
    }

    public Customer findById(String id) {
        return customers.stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    public List<Customer> search(String key) {
        return customers.stream().filter(c -> c.getId().contains(key) || c.getName().toLowerCase().contains(key.toLowerCase()) || c.getPhone().contains(key)).collect(Collectors.toList());
    }

    public List<Customer> listAll() { return customers; }
}
