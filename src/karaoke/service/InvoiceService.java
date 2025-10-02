package karaoke.service;

import karaoke.model.*;
import karaoke.util.FileUtil;
import karaoke.util.IdUtil;

import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

public class InvoiceService {
    private final String FILE = "invoices.txt";
    private List<Invoice> invoices = new ArrayList<>();

    private RoomService roomService;
    private CustomerService customerService;
    private ServiceService serviceService;
    private BookingService bookingService;

    public InvoiceService(RoomService roomService, CustomerService customerService,
                          ServiceService serviceService, BookingService bookingService) {
        this.roomService = roomService; this.customerService = customerService;
        this.serviceService = serviceService; this.bookingService = bookingService;
        load();
    }

    public void load() {
        invoices.clear();
        List<String> lines = FileUtil.readLines(FILE);
        for (String l : lines) {
            if (l.trim().isEmpty()) continue;
            invoices.add(Invoice.fromFileString(l));
        }
    }

    public void save() {
        List<String> lines = invoices.stream().map(Invoice::toFileString).collect(Collectors.toList());
        FileUtil.writeLines(FILE, lines);
    }

    public Invoice createInvoiceFromBooking(String bookingId) {
        Booking b = bookingService.findById(bookingId);
        if (b == null) return null;
        Room r = roomService.findById(b.getRoomId());
        Customer c = customerService.findById(b.getCustomerId());
        if (r == null || c == null) return null;
        // compute room cost by hours
        double minutes = Duration.between(b.getStart(), b.getEnd()).toMinutes();
        double hours = minutes / 60.0;
        double roomCost = hours * r.getPricePerHour();
        // services
        List<ServiceItem> items = serviceService.findByBookingId(bookingId);
        double serviceCost = items.stream().mapToDouble(ServiceItem::getTotal).sum();
        double subtotal = roomCost + serviceCost;
        double discount = c.getDiscountPercent();
        double total = subtotal * (1 - discount/100.0);
        String id = IdUtil.genId("INV");
        Invoice inv = new Invoice(id, bookingId, roomCost, serviceCost, discount, total);
        invoices.add(inv); save(); return inv;
    }

    public boolean delete(String id) {
        boolean removed = invoices.removeIf(i -> i.getId().equals(id));
        if (removed) save();
        return removed;
    }

    public List<Invoice> listAll() { return invoices; }

    public Invoice findById(String id) {
        return invoices.stream().filter(i -> i.getId().equals(id)).findFirst().orElse(null);
    }
}
