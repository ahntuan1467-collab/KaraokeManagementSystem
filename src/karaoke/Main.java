package karaoke;

import karaoke.model.*;
import karaoke.service.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        // --- Khởi tạo các service ---
        RoomService roomService = new RoomService();
        ServiceService serviceService = new ServiceService();
        CustomerService customerService = new CustomerService();
        BookingService bookingService = new BookingService();
        InvoiceService invoiceService = new InvoiceService(roomService, customerService, serviceService, bookingService);

        // --- Thêm dữ liệu mẫu cho phòng ---
        roomService.addRoom(new Room("R01", "Phòng VIP 1", "VIP", 10, 200000, "Available"));
        roomService.addRoom(new Room("R02", "Phòng VIP 2", "VIP", 10, 220000, "Available"));
        roomService.addRoom(new Room("R03", "Phòng thường 1", "Standard", 6, 150000, "Available"));
        roomService.addRoom(new Room("R04", "Phòng thường 2", "Standard", 6, 150000, "Available"));
        roomService.addRoom(new Room("R05", "Phòng mini", "Mini", 4, 100000, "Available"));

        // --- Thêm dữ liệu mẫu cho dịch vụ ---
        serviceService.addService(new Service("S01", "Nước suối", 10000, 100));
        serviceService.addService(new Service("S02", "Bia Tiger", 25000, 50));
        serviceService.addService(new Service("S03", "Trái cây", 50000, 20));
        serviceService.addService(new Service("S04", "Snack", 15000, 40));
        serviceService.addService(new Service("S05", "Thuốc lá", 30000, 30));

        // --- Thêm dữ liệu mẫu cho booking ---
        bookingService.addBooking(new Booking("B01", "R01", "Nguyễn Văn A",
                LocalDateTime.parse("2025-10-01 18:00", formatter),
                LocalDateTime.parse("2025-10-01 20:00", formatter)
        ));
        bookingService.addBooking(new Booking("B02", "R02", "Lê Thị B",
                LocalDateTime.parse("2025-10-02 19:00", formatter),
                LocalDateTime.parse("2025-10-02 22:00", formatter)
        ));
        bookingService.addBooking(new Booking("B03", "R03", "Phạm Văn C",
                LocalDateTime.parse("2025-10-03 17:30", formatter),
                LocalDateTime.parse("2025-10-03 19:30", formatter)
        ));
        bookingService.addBooking(new Booking("B04", "R04", "Trần Thị D",
                LocalDateTime.parse("2025-10-04 20:00", formatter),
                LocalDateTime.parse("2025-10-04 23:00", formatter)
        ));
        bookingService.addBooking(new Booking("B05", "R05", "Hoàng Văn E",
                LocalDateTime.parse("2025-10-05 18:30", formatter),
                LocalDateTime.parse("2025-10-05 20:30", formatter)
        ));

        // --- Thêm dữ liệu mẫu cho hóa đơn ---
        Booking b01 = bookingService.findById("B01");
        Booking b02 = bookingService.findById("B02");
        Booking b03 = bookingService.findById("B03");
        Booking b04 = bookingService.findById("B04");
        Booking b05 = bookingService.findById("B05");

        invoiceService.addInvoice(new Invoice("I01", b01.getId(), 400000, 20000, 0, 420000));
        invoiceService.addInvoice(new Invoice("I02", b02.getId(), 660000, 40000, 0, 700000));
        invoiceService.addInvoice(new Invoice("I03", b03.getId(), 300000, 10000, 0, 310000));
        invoiceService.addInvoice(new Invoice("I04", b04.getId(), 450000, 30000, 0, 480000));
        invoiceService.addInvoice(new Invoice("I05", b05.getId(), 200000, 20000, 0, 220000));

        // --- Menu ---
        int choice;
        do {
            System.out.println("\n=== HỆ THỐNG QUẢN LÝ KARAOKE ===");
            System.out.println("1. Quản lý phòng");
            System.out.println("2. Quản lý dịch vụ");
            System.out.println("3. Quản lý đặt phòng");
            System.out.println("4. Quản lý hóa đơn");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    roomService.getAllRooms().forEach(System.out::println);
                    break;
                case 2:
                    serviceService.getAllServices().forEach(System.out::println);
                    break;
                case 3:
                    bookingService.getAllBookings().forEach(System.out::println);
                    break;
                case 4:
                    invoiceService.getAllInvoices().forEach(System.out::println);
                    break;
                case 0:
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }
}
