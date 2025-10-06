package karaoke.service;

import karaoke.model.Invoice;
import java.util.ArrayList;
import java.util.List;

public class InvoiceService {
    private List<Invoice> invoices = new ArrayList<>();

    public InvoiceService(RoomService roomService, CustomerService customerService, ServiceService serviceService, BookingService bookingService) {
        // Constructor dùng các service khác nếu cần
    }

    public void addInvoice(Invoice invoice) {
        invoices.add(invoice);
    }

    public List<Invoice> getAllInvoices() {
        return invoices;
    }

    public Invoice findById(String id) {
        return invoices.stream().filter(i -> i.getId().equals(id)).findFirst().orElse(null);
    }
}
