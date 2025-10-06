package karaoke.service;

import karaoke.model.Invoice;
import java.io.*;
import java.util.*;

public class InvoiceService {
    private List<Invoice> invoices = new ArrayList<>();

    public void addInvoice(Invoice i) { invoices.add(i); }

    public Invoice findById(String id) {
        for (Invoice i : invoices) {
            if (i.getId().equalsIgnoreCase(id)) return i;
        }
        return null;
    }

    public boolean removeInvoice(String id) {
        return invoices.removeIf(i -> i.getId().equalsIgnoreCase(id));
    }

    public List<Invoice> getAllInvoices() {
        return invoices;
    }

    public void loadFromFile() {
        File f = new File("invoices.txt");
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 6)
                    invoices.add(new Invoice(p[0], p[1], Double.parseDouble(p[2]),
                            Double.parseDouble(p[3]), Double.parseDouble(p[4]), Double.parseDouble(p[5])));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("invoices.txt"))) {
            for (Invoice i : invoices) {
                pw.println(String.join(",", i.getId(), i.getBookingId(),
                        String.valueOf(i.getRoomCost()), String.valueOf(i.getServiceCost()),
                        String.valueOf(i.getDiscountPercent()), String.valueOf(i.getTotal())));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
