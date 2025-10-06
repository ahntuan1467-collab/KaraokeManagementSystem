package karaoke.service;

import karaoke.model.Invoice;
import karaoke.model.Booking;
import java.util.ArrayList;
import java.util.List;

public class InvoiceService {
    private List<Invoice> invoices = new ArrayList<>();
    private RoomService roomService;
    private ServiceService serviceService;
    private BookingService bookingService;

    // Constructor
    public InvoiceService(RoomService roomService, ServiceService serviceService, BookingService bookingService) {
        this.roomService = roomService;
        this.serviceService = serviceService;
        this.bookingService = bookingService;
    }

    // Thêm hóa đơn
    public void addInvoice(Invoice invoice) {
        invoices.add(invoice);
    }

    // Hiển thị tất cả hóa đơn
    public void displayAllInvoices() {
        System.out.println("\n--- DANH SÁCH HÓA ĐƠN ---");
        if (invoices.isEmpty()) {
            System.out.println("Chưa có hóa đơn nào.");
        } else {
            for (Invoice i : invoices) {
                System.out.println(i);
            }
        }
    }

    // Lấy danh sách tất cả hóa đơn
    public List<Invoice> getAllInvoices() {
        return invoices;
    }

    // Tìm hóa đơn theo ID
    public Invoice findById(String id) {
        for (Invoice i : invoices) {
            if (i.getId().equalsIgnoreCase(id)) {
                return i;
            }
        }
        return null;
    }
}
