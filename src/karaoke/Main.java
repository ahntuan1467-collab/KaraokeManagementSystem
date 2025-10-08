package karaoke;

import karaoke.util.ExceptionUtil;
import karaoke.model.*;
import karaoke.service.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

            // --- Khởi tạo service ---
            RoomService roomService = new RoomService();
            ServiceService serviceService = new ServiceService();
            CustomerService customerService = new CustomerService();
            BookingService bookingService = new BookingService();
            InvoiceService invoiceService = new InvoiceService();

            // --- Load dữ liệu từ file ---
            roomService.loadFromFile();
            serviceService.loadFromFile();
            customerService.loadFromFile();
            bookingService.loadFromFile();
            invoiceService.loadFromFile();

            int choice;
            do {
                System.out.println("\n=== HỆ THỐNG QUẢN LÝ KARAOKE ===");
                System.out.println("1. Quản lý phòng");
                System.out.println("2. Quản lý dịch vụ");
                System.out.println("3. Quản lý khách hàng");
                System.out.println("4. Quản lý đặt phòng");
                System.out.println("5. Quản lý hóa đơn");
                System.out.println("0. Thoát");
                System.out.print("Chọn chức năng: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> manageRooms(sc, roomService);
                    case 2 -> manageServices(sc, serviceService);
                    case 3 -> manageCustomers(sc, customerService);
                    case 4 -> manageBookings(sc, bookingService, roomService, customerService);
                    case 5 -> manageInvoices(sc, invoiceService, bookingService);
                    case 0 -> System.out.println("Tạm biệt!");
                    default -> System.out.println("Lựa chọn không hợp lệ!");
                }

                // --- Lưu dữ liệu ---
                roomService.saveToFile();
                serviceService.saveToFile();
                customerService.saveToFile();
                bookingService.saveToFile();
                invoiceService.saveToFile();

            } while (choice != 0);

        } catch (Exception e) {
            ExceptionUtil.handle(e);
            System.err.println("Lỗi hệ thống: " + e.getMessage());
        }
    }

    // --- Room CRUD ---
    public static void manageRooms(Scanner sc, RoomService roomService) {
        try {
            int ch;
            do {
                System.out.println("\n--- QUẢN LÝ PHÒNG ---");
                System.out.println("1. Thêm phòng");
                System.out.println("2. Sửa phòng");
                System.out.println("3. Xóa phòng");
                System.out.println("4. Hiển thị phòng");
                System.out.println("0. Quay lại");
                System.out.print("Chọn: ");
                ch = Integer.parseInt(sc.nextLine());
                switch (ch) {
                    case 1 -> {
                        System.out.print("Mã phòng: "); String id = sc.nextLine();
                        System.out.print("Tên phòng: "); String name = sc.nextLine();
                        System.out.print("Loại phòng: "); String type = sc.nextLine();
                        System.out.print("Sức chứa: "); int capacity = Integer.parseInt(sc.nextLine());
                        System.out.print("Giá/giờ: "); double price = Double.parseDouble(sc.nextLine());
                        System.out.print("Trạng thái: "); String status = sc.nextLine();
                        roomService.addRoom(new Room(id, name, type, capacity, price, status));
                        System.out.println("Thêm phòng thành công!");
                    }
                    case 2 -> {
                        System.out.print("Mã phòng cần sửa: "); String id = sc.nextLine();
                        Room r = roomService.findById(id);
                        if (r != null) {
                            System.out.print("Tên mới: "); r.setName(sc.nextLine());
                            System.out.print("Loại mới: "); r.setType(sc.nextLine());
                            System.out.print("Sức chứa mới: "); r.setCapacity(Integer.parseInt(sc.nextLine()));
                            System.out.print("Giá/giờ mới: "); r.setPricePerHour(Double.parseDouble(sc.nextLine()));
                            System.out.print("Trạng thái mới: "); r.setStatus(sc.nextLine());
                            System.out.println("Cập nhật phòng thành công!");
                        } else System.out.println("Không tìm thấy phòng!");
                    }
                    case 3 -> {
                        System.out.print("Mã phòng cần xóa: "); String id = sc.nextLine();
                        if (roomService.removeRoom(id)) System.out.println("Xóa thành công!");
                        else System.out.println("Không tìm thấy phòng!");
                    }
                    case 4 -> roomService.getAllRooms().forEach(System.out::println);
                    case 0 -> System.out.println("Quay lại menu chính.");
                    default -> System.out.println("Lựa chọn không hợp lệ!");
                }
            } while (ch != 0);

        } catch (Exception e) {
            ExceptionUtil.handle(e);
            System.err.println("Lỗi quản lý phòng: " + e.getMessage());
        }
    }

    // --- Service CRUD ---
    public static void manageServices(Scanner sc, ServiceService serviceService) {
        try {
            int ch;
            do {
                System.out.println("\n--- QUẢN LÝ DỊCH VỤ ---");
                System.out.println("1. Thêm dịch vụ");
                System.out.println("2. Sửa dịch vụ");
                System.out.println("3. Xóa dịch vụ");
                System.out.println("4. Hiển thị dịch vụ");
                System.out.println("0. Quay lại");
                System.out.print("Chọn: ");
                ch = Integer.parseInt(sc.nextLine());
                switch (ch) {
                    case 1 -> {
                        System.out.print("Mã dịch vụ: "); String id = sc.nextLine();
                        System.out.print("Tên dịch vụ: "); String name = sc.nextLine();
                        System.out.print("Giá: "); double price = Double.parseDouble(sc.nextLine());
                        System.out.print("Số lượng: "); int qty = Integer.parseInt(sc.nextLine());
                        serviceService.addService(new Service(id, name, price, qty));
                        System.out.println("Thêm dịch vụ thành công!");
                    }
                    case 2 -> {
                        System.out.print("Mã dịch vụ cần sửa: "); String id = sc.nextLine();
                        Service s = serviceService.findById(id);
                        if (s != null) {
                            System.out.print("Tên mới: "); s.setName(sc.nextLine());
                            System.out.print("Giá mới: "); s.setPrice(Double.parseDouble(sc.nextLine()));
                            System.out.print("Số lượng mới: "); s.setQuantity(Integer.parseInt(sc.nextLine()));
                            System.out.println("Cập nhật dịch vụ thành công!");
                        } else System.out.println("Không tìm thấy dịch vụ!");
                    }
                    case 3 -> {
                        System.out.print("Mã dịch vụ cần xóa: "); String id = sc.nextLine();
                        if (serviceService.removeService(id)) System.out.println("Xóa thành công!");
                        else System.out.println("Không tìm thấy dịch vụ!");
                    }
                    case 4 -> serviceService.getAllServices().forEach(System.out::println);
                    case 0 -> System.out.println("Quay lại menu chính.");
                    default -> System.out.println("Lựa chọn không hợp lệ!");
                }
            } while (ch != 0);

        } catch (Exception e) {
            ExceptionUtil.handle(e);
            System.err.println("Lỗi quản lý dịch vụ: " + e.getMessage());
        }
    }

    // --- Customer CRUD ---
    public static void manageCustomers(Scanner sc, CustomerService customerService) {
        try {
            int ch;
            do {
                System.out.println("\n--- QUẢN LÝ KHÁCH HÀNG ---");
                System.out.println("1. Thêm khách hàng");
                System.out.println("2. Sửa khách hàng");
                System.out.println("3. Xóa khách hàng");
                System.out.println("4. Hiển thị khách hàng");
                System.out.println("0. Quay lại");
                System.out.print("Chọn: ");
                ch = Integer.parseInt(sc.nextLine());
                switch (ch) {
                    case 1 -> {
                        System.out.print("Mã KH: "); String id = sc.nextLine();
                        System.out.print("Tên KH: "); String name = sc.nextLine();
                        System.out.print("SĐT: "); String phone = sc.nextLine();
                        System.out.print("Loại thẻ: "); String card = sc.nextLine();
                        System.out.print("Giảm giá (%): "); double discount = Double.parseDouble(sc.nextLine());
                        System.out.print("Ghi chú: "); String note = sc.nextLine();
                        customerService.addCustomer(new Customer(id, name, phone, card, discount, note));
                        System.out.println("Thêm khách hàng thành công!");
                    }
                    case 2 -> {
                        System.out.print("Mã KH cần sửa: "); String id = sc.nextLine();
                        Customer c = customerService.findById(id);
                        if (c != null) {
                            System.out.print("Tên mới: "); c.setName(sc.nextLine());
                            System.out.print("SĐT mới: "); c.setPhone(sc.nextLine());
                            System.out.print("Loại thẻ mới: "); c.setCardType(sc.nextLine());
                            System.out.print("Giảm giá mới (%): "); c.setDiscountPercent(Double.parseDouble(sc.nextLine()));
                            System.out.print("Ghi chú mới: "); c.setNote(sc.nextLine());
                            System.out.println("Cập nhật khách hàng thành công!");
                        } else System.out.println("Không tìm thấy khách hàng!");
                    }
                    case 3 -> {
                        System.out.print("Mã KH cần xóa: "); String id = sc.nextLine();
                        if (customerService.removeCustomer(id)) System.out.println("Xóa thành công!");
                        else System.out.println("Không tìm thấy khách hàng!");
                    }
                    case 4 -> customerService.getAllCustomers().forEach(System.out::println);
                    case 0 -> System.out.println("Quay lại menu chính.");
                    default -> System.out.println("Lựa chọn không hợp lệ!");
                }
            } while (ch != 0);

        } catch (Exception e) {
            ExceptionUtil.handle(e);
            System.err.println("Lỗi quản lý khách hàng: " + e.getMessage());
        }
    }

    // --- Booking CRUD ---
    public static void manageBookings(Scanner sc, BookingService bookingService, RoomService roomService, CustomerService customerService) {
        try {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            int ch;
            do {
                System.out.println("\n--- QUẢN LÝ ĐẶT PHÒNG ---");
                System.out.println("1. Thêm đặt phòng");
                System.out.println("2. Sửa đặt phòng");
                System.out.println("3. Xóa đặt phòng");
                System.out.println("4. Hiển thị đặt phòng");
                System.out.println("0. Quay lại");
                System.out.print("Chọn: ");
                ch = Integer.parseInt(sc.nextLine());
                switch (ch) {
                    case 1 -> {
                        System.out.print("Mã đặt: "); String id = sc.nextLine();
                        System.out.print("Mã KH: "); String cid = sc.nextLine();
                        System.out.print("Mã phòng: "); String rid = sc.nextLine();
                        System.out.print("Giờ bắt đầu (yyyy-MM-dd HH:mm): "); LocalDateTime start = LocalDateTime.parse(sc.nextLine(), dtf);
                        System.out.print("Giờ kết thúc (yyyy-MM-dd HH:mm): "); LocalDateTime end = LocalDateTime.parse(sc.nextLine(), dtf);
                        System.out.print("Tổng tiền: "); double total = Double.parseDouble(sc.nextLine());
                        bookingService.addBooking(new Booking(id, cid, rid, start, end, total));
                        System.out.println("Thêm đặt phòng thành công!");
                    }
                    case 2 -> {
                        System.out.print("Mã đặt cần sửa: "); String id = sc.nextLine();
                        Booking b = bookingService.findById(id);
                        if (b != null) {
                            System.out.print("Mã KH mới: "); b.setCustomerId(sc.nextLine());
                            System.out.print("Mã phòng mới: "); b.setRoomId(sc.nextLine());
                            System.out.print("Giờ bắt đầu mới (yyyy-MM-dd HH:mm): "); b.setStart(LocalDateTime.parse(sc.nextLine(), dtf));
                            System.out.print("Giờ kết thúc mới (yyyy-MM-dd HH:mm): "); b.setEnd(LocalDateTime.parse(sc.nextLine(), dtf));
                            System.out.print("Tổng tiền mới: "); b.setTotal(Double.parseDouble(sc.nextLine()));
                            System.out.println("Cập nhật đặt phòng thành công!");
                        } else System.out.println("Không tìm thấy đặt phòng!");
                    }
                    case 3 -> {
                        System.out.print("Mã đặt cần xóa: "); String id = sc.nextLine();
                        if (bookingService.removeBooking(id)) System.out.println("Xóa thành công!");
                        else System.out.println("Không tìm thấy đặt phòng!");
                    }
                    case 4 -> bookingService.getAllBookings().forEach(System.out::println);
                    case 0 -> System.out.println("Quay lại menu chính.");
                    default -> System.out.println("Lựa chọn không hợp lệ!");
                }
            } while (ch != 0);

        } catch (Exception e) {
            ExceptionUtil.handle(e);
            System.err.println("Lỗi quản lý đặt phòng: " + e.getMessage());
        }
    }

    // --- Invoice CRUD ---
    public static void manageInvoices(Scanner sc, InvoiceService invoiceService, BookingService bookingService) {
        try {
            int ch;
            do {
                System.out.println("\n--- QUẢN LÝ HÓA ĐƠN ---");
                System.out.println("1. Thêm hóa đơn");
                System.out.println("2. Sửa hóa đơn");
                System.out.println("3. Xóa hóa đơn");
                System.out.println("4. Hiển thị hóa đơn");
                System.out.println("0. Quay lại");
                System.out.print("Chọn: ");
                ch = Integer.parseInt(sc.nextLine());
                switch (ch) {
                    case 1 -> {
                        System.out.print("Mã HĐ: "); String id = sc.nextLine();
                        System.out.print("Mã đặt: "); String bid = sc.nextLine();
                        Booking b = bookingService.findById(bid);
                        if (b == null) {
                            System.out.println("Không tìm thấy đặt phòng!");
                            break;
                        }
                        System.out.print("Tiền phòng: "); double roomCost = Double.parseDouble(sc.nextLine());
                        System.out.print("Tiền dịch vụ: "); double serviceCost = Double.parseDouble(sc.nextLine());
                        System.out.print("Giảm giá (%): "); double discount = Double.parseDouble(sc.nextLine());
                        double total = (roomCost + serviceCost) * (1 - discount / 100);
                        invoiceService.addInvoice(new Invoice(id, bid, roomCost, serviceCost, discount, total));
                        System.out.println("Thêm hóa đơn thành công!");
                    }
                    case 2 -> {
                        System.out.print("Mã HĐ cần sửa: "); String id = sc.nextLine();
                        Invoice inv = invoiceService.findById(id);
                        if (inv != null) {
                            System.out.print("Mã đặt mới: "); inv.setBookingId(sc.nextLine());
                            System.out.print("Tiền phòng mới: "); inv.setRoomCost(Double.parseDouble(sc.nextLine()));
                            System.out.print("Tiền dịch vụ mới: "); inv.setServiceCost(Double.parseDouble(sc.nextLine()));
                            System.out.print("Giảm giá mới (%): "); inv.setDiscountPercent(Double.parseDouble(sc.nextLine()));
                            double total = (inv.getRoomCost() + inv.getServiceCost()) * (1 - inv.getDiscountPercent() / 100);
                            inv.setTotal(total);
                            System.out.println("Cập nhật hóa đơn thành công!");
                        } else System.out.println("Không tìm thấy hóa đơn!");
                    }
                    case 3 -> {
                        System.out.print("Mã HĐ cần xóa: "); String id = sc.nextLine();
                        if (invoiceService.removeInvoice(id)) System.out.println("Xóa hóa đơn thành công!");
                        else System.out.println("Không tìm thấy hóa đơn!");
                    }
                    case 4 -> invoiceService.getAllInvoices().forEach(System.out::println);
                    case 0 -> System.out.println("Quay lại menu chính.");
                    default -> System.out.println("Lựa chọn không hợp lệ!");
                }
            } while (ch != 0);

        } catch (Exception e) {
            ExceptionUtil.handle(e);
            System.err.println("Lỗi quản lý hóa đơn: " + e.getMessage());
        }
    }
}
