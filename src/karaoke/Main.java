package karaoke;

import karaoke.model.*;
import karaoke.service.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Khởi tạo các service
        RoomService roomService = new RoomService();
        ServiceService serviceService = new ServiceService();
        BookingService bookingService = new BookingService();
        InvoiceService invoiceService = new InvoiceService(roomService, serviceService, bookingService);

        // --- Thêm dữ liệu mẫu cho phòng ---
        roomService.addRoom(new Room("R01", "Phòng VIP 1", "VIP", 200000, true));
        roomService.addRoom(new Room("R02", "Phòng VIP 2", "VIP", 220000, true));
        roomService.addRoom(new Room("R03", "Phòng thường 1", "Standard", 150000, true));
        roomService.addRoom(new Room("R04", "Phòng thường 2", "Standard", 150000, true));
        roomService.addRoom(new Room("R05", "Phòng mini", "Mini", 100000, true));

        // --- Thêm dữ liệu mẫu cho dịch vụ ---
        serviceService.addService(new Service("S01", "Nước suối", 10000, 100));
        serviceService.addService(new Service("S02", "Bia Tiger", 25000, 50));
        serviceService.addService(new Service("S03", "Trái cây", 50000, 20));
        serviceService.addService(new Service("S04", "Snack", 15000, 40));
        serviceService.addService(new Service("S05", "Thuốc lá", 30000, 30));

        // --- Thêm dữ liệu mẫu cho booking ---
        bookingService.addBooking(new Booking("B01", "R01", "Nguyễn Văn A", "18:00", "20:00", 400000));
        bookingService.addBooking(new Booking("B02", "R02", "Lê Thị B", "19:00", "22:00", 660000));
        bookingService.addBooking(new Booking("B03", "R03", "Phạm Văn C", "17:30", "19:30", 300000));
        bookingService.addBooking(new Booking("B04", "R04", "Trần Thị D", "20:00", "23:00", 450000));
        bookingService.addBooking(new Booking("B05", "R05", "Hoàng Văn E", "18:30", "20:30", 200000));

        // --- Thêm dữ liệu mẫu cho hóa đơn ---
        invoiceService.addInvoice(new Invoice("I01", bookingService.findById("B01"), 420000));
        invoiceService.addInvoice(new Invoice("I02", bookingService.findById("B02"), 700000));
        invoiceService.addInvoice(new Invoice("I03", bookingService.findById("B03"), 310000));
        invoiceService.addInvoice(new Invoice("I04", bookingService.findById("B04"), 480000));
        invoiceService.addInvoice(new Invoice("I05", bookingService.findById("B05"), 220000));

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
                    roomService.displayAllRooms();
                    break;
                case 2:
                    serviceService.displayAllServices();
                    break;
                case 3:
                    bookingService.displayAllBookings();
                    break;
                case 4:
                    invoiceService.displayAllInvoices();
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
