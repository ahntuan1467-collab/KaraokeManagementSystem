package karaoke;

import karaoke.model.*;
import karaoke.service.*;
import karaoke.util.IdUtil;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {
    static final DateTimeFormatter F = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        RoomService roomService = new RoomService();
        CustomerService customerService = new CustomerService();
        BookingService bookingService = new BookingService();
        ServiceService serviceService = new ServiceService();
        InvoiceService invoiceService = new InvoiceService(roomService, customerService, serviceService, bookingService);

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== KARAOKE MANAGEMENT =====");
            System.out.println("1. Quản lý Phòng");
            System.out.println("2. Quản lý Khách hàng");
            System.out.println("3. Quản lý Đặt phòng");
            System.out.println("4. Quản lý Dịch vụ (Order)");
            System.out.println("5. Quản lý Hóa đơn");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            String choice = sc.nextLine();
            switch (choice) {
                case "1": roomMenu(sc, roomService); break;
                case "2": customerMenu(sc, customerService); break;
                case "3": bookingMenu(sc, bookingService, roomService, customerService); break;
                case "4": serviceMenu(sc, serviceService, bookingService); break;
                case "5": invoiceMenu(sc, invoiceService); break;
                case "0": System.out.println("Thoát."); System.exit(0); break;
                default: System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    // Room menu
    private static void roomMenu(Scanner sc, RoomService rs) {
        while (true) {
            System.out.println("\n--- ROOM MENU ---");
            System.out.println("1. Thêm phòng");
            System.out.println("2. Sửa phòng");
            System.out.println("3. Xóa phòng");
            System.out.println("4. Tìm phòng");
            System.out.println("5. Hiển thị tất cả");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            String c = sc.nextLine();
            try {
                if (c.equals("1")) {
                    String id = IdUtil.genId("ROOM");
                    System.out.print("Tên phòng: "); String name = sc.nextLine();
                    System.out.print("Loại phòng: "); String type = sc.nextLine();
                    System.out.print("Sức chứa: "); int cap = Integer.parseInt(sc.nextLine());
                    System.out.print("Giá/giờ: "); double price = Double.parseDouble(sc.nextLine());
                    System.out.print("Trạng thái: "); String status = sc.nextLine();
                    rs.add(new Room(id, name, type, cap, price, status));
                    System.out.println("Đã thêm: " + id);
                } else if (c.equals("2")) {
                    System.out.print("Mã phòng cần sửa: "); String id = sc.nextLine();
                    System.out.print("Tên mới (enter để giữ): "); String name = sc.nextLine(); if (name.isEmpty()) name = null;
                    System.out.print("Loại mới (enter để giữ): "); String type = sc.nextLine(); if (type.isEmpty()) type=null;
                    System.out.print("Sức chứa mới (enter để giữ): "); String capS = sc.nextLine(); Integer cap = capS.isEmpty()?null:Integer.parseInt(capS);
                    System.out.print("Giá/giờ mới (enter để giữ): "); String priceS = sc.nextLine(); Double price = priceS.isEmpty()?null:Double.parseDouble(priceS);
                    System.out.print("Trạng thái mới (enter để giữ): "); String status = sc.nextLine(); if (status.isEmpty()) status=null;
                    boolean ok = rs.edit(id, name, type, cap, price, status);
                    System.out.println(ok ? "Sửa thành công." : "Không tìm thấy mã.");
                } else if (c.equals("3")) {
                    System.out.print("Mã phòng cần xóa: "); String id = sc.nextLine();
                    boolean ok = rs.delete(id);
                    System.out.println(ok ? "Đã xóa." : "Không tìm thấy.");
                } else if (c.equals("4")) {
                    System.out.print("Từ khóa: "); String kw = sc.nextLine();
                    List<Room> list = rs.search(kw);
                    list.forEach(System.out::println);
                } else if (c.equals("5")) {
                    rs.listAll().forEach(System.out::println);
                } else if (c.equals("0")) break;
            } catch (Exception ex) { System.out.println("Lỗi: " + ex.getMessage()); }
        }
    }

    // Customer menu
    private static void customerMenu(Scanner sc, CustomerService cs) {
        while (true) {
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1. Thêm KH");
            System.out.println("2. Sửa KH");
            System.out.println("3. Xóa KH");
            System.out.println("4. Tìm KH");
            System.out.println("5. Hiển thị tất cả");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            String c = sc.nextLine();
            try {
                if (c.equals("1")) {
                    String id = IdUtil.genId("CUST");
                    System.out.print("Tên KH: "); String name = sc.nextLine();
                    System.out.print("SĐT: "); String phone = sc.nextLine();
                    System.out.print("Loại thẻ: "); String card = sc.nextLine();
                    System.out.print("Giảm giá (%) : "); double d = Double.parseDouble(sc.nextLine());
                    System.out.print("Ghi chú: "); String note = sc.nextLine();
                    cs.add(new Customer(id, name, phone, card, d, note));
                    System.out.println("Đã thêm: " + id);
                } else if (c.equals("2")) {
                    System.out.print("Mã KH cần sửa: "); String id = sc.nextLine();
                    System.out.print("Tên mới (enter để giữ): "); String name = sc.nextLine(); if(name.isEmpty()) name=null;
                    System.out.print("SĐT mới (enter để giữ): "); String phone = sc.nextLine(); if(phone.isEmpty()) phone=null;
                    System.out.print("Loại thẻ mới (enter để giữ): "); String card = sc.nextLine(); if(card.isEmpty()) card=null;
                    System.out.print("Giảm giá mới (%) (enter để giữ): "); String dS = sc.nextLine(); Double d = dS.isEmpty()?null:Double.parseDouble(dS);
                    System.out.print("Ghi chú mới (enter để giữ): "); String note = sc.nextLine(); if(note.isEmpty()) note=null;
                    boolean ok = cs.edit(id, name, phone, card, d, note);
                    System.out.println(ok ? "Sửa thành công." : "Không tìm thấy.");
                } else if (c.equals("3")) {
                    System.out.print("Mã KH cần xóa: "); String id = sc.nextLine();
                    boolean ok = cs.delete(id); System.out.println(ok ? "Đã xóa." : "Không tìm thấy.");
                } else if (c.equals("4")) {
                    System.out.print("Từ khóa: "); String kw = sc.nextLine();
                    cs.search(kw).forEach(System.out::println);
                } else if (c.equals("5")) cs.listAll().forEach(System.out::println);
                else if (c.equals("0")) break;
            } catch (Exception ex) { System.out.println("Lỗi: " + ex.getMessage()); }
        }
    }

    // Booking menu
    private static void bookingMenu(Scanner sc, BookingService bs, RoomService rs, CustomerService cs) {
        while (true) {
            System.out.println("\n--- BOOKING MENU ---");
            System.out.println("1. Thêm đặt phòng");
            System.out.println("2. Sửa đặt phòng");
            System.out.println("3. Hủy đặt phòng");
            System.out.println("4. Tìm đặt phòng");
            System.out.println("5. Hiển thị tất cả");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            String c = sc.nextLine();
            try {
                if (c.equals("1")) {
                    String id = IdUtil.genId("BOOK");
                    System.out.print("Mã KH: "); String cust = sc.nextLine();
                    if (cs.findById(cust) == null) { System.out.println("Không tìm thấy KH."); continue; }
                    System.out.print("Mã phòng: "); String roomId = sc.nextLine();
                    Room r = rs.findById(roomId); if (r == null) { System.out.println("Không tìm thấy phòng."); continue; }
                    System.out.print("Bắt đầu (yyyy-MM-dd HH:mm): "); LocalDateTime start = LocalDateTime.parse(sc.nextLine(), F);
                    System.out.print("Kết thúc (yyyy-MM-dd HH:mm): "); LocalDateTime end = LocalDateTime.parse(sc.nextLine(), F);
                    if (!bs.isAvailable(roomId, start, end)) { System.out.println("Phòng đã bị đặt/không trống vào khoảng này."); continue; }
                    boolean ok = bs.add(new Booking(id, cust, roomId, start, end));
                    System.out.println(ok ? "Đã đặt: " + id : "Đặt thất bại.");
                } else if (c.equals("2")) {
                    System.out.print("Mã đặt cần sửa: "); String id = sc.nextLine();
                    System.out.print("Mã KH mới (enter để giữ): "); String cust = sc.nextLine(); if (cust.isEmpty()) cust = null;
                    System.out.print("Mã phòng mới (enter để giữ): "); String roomId = sc.nextLine(); if (roomId.isEmpty()) roomId=null;
                    System.out.print("Bắt đầu mới (yyyy-MM-dd HH:mm) (enter để giữ): "); String sS = sc.nextLine(); LocalDateTime s = sS.isEmpty()?null:LocalDateTime.parse(sS, F);
                    System.out.print("Kết thúc mới (yyyy-MM-dd HH:mm) (enter để giữ): "); String eS = sc.nextLine(); LocalDateTime e = eS.isEmpty()?null:LocalDateTime.parse(eS, F);
                    boolean ok = bs.edit(id, roomId, cust, s, e);
                    System.out.println(ok ? "Sửa thành công." : "Sửa thất bại/không hợp lệ.");
                } else if (c.equals("3")) {
                    System.out.print("Mã đặt cần xóa: "); String id = sc.nextLine();
                    boolean ok = bs.delete(id); System.out.println(ok ? "Đã xóa." : "Không tìm thấy.");
                } else if (c.equals("4")) {
                    System.out.print("Từ khóa: "); String kw = sc.nextLine();
                    bs.search(kw).forEach(System.out::println);
                } else if (c.equals("5")) bs.listAll().forEach(System.out::println);
                else if (c.equals("0")) break;
            } catch (Exception ex) { System.out.println("Lỗi: " + ex.getMessage()); }
        }
    }

    // Service menu (order items)
    private static void serviceMenu(Scanner sc, ServiceService ss, BookingService bs) {
        while (true) {
            System.out.println("\n--- SERVICE (ORDER) MENU ---");
            System.out.println("1. Thêm dịch vụ vào booking");
            System.out.println("2. Xóa dịch vụ");
            System.out.println("3. Tìm dịch vụ theo booking");
            System.out.println("4. Hiển thị tất cả dịch vụ");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            String c = sc.nextLine();
            try {
                if (c.equals("1")) {
                    String id = IdUtil.genId("SV");
                    System.out.print("Mã booking: "); String bid = sc.nextLine();
                    if (bs.findById(bid) == null) { System.out.println("Không tìm thấy booking."); continue; }
                    System.out.print("Tên món/dịch vụ: "); String name = sc.nextLine();
                    System.out.print("Số lượng: "); int qty = Integer.parseInt(sc.nextLine());
                    System.out.print("Đơn giá: "); double up = Double.parseDouble(sc.nextLine());
                    ss.add(new ServiceItem(id, bid, name, qty, up));
                    System.out.println("Đã thêm dịch vụ: " + id);
                } else if (c.equals("2")) {
                    System.out.print("Mã dịch vụ cần xóa: "); String id = sc.nextLine();
                    boolean ok = ss.delete(id); System.out.println(ok ? "Đã xóa." : "Không tìm thấy.");
                } else if (c.equals("3")) {
                    System.out.print("Mã booking: "); String bid = sc.nextLine();
                    ss.findByBookingId(bid).forEach(System.out::println);
                } else if (c.equals("4")) ss.listAll().forEach(System.out::println);
                else if (c.equals("0")) break;
            } catch (Exception ex) { System.out.println("Lỗi: " + ex.getMessage()); }
        }
    }

    // Invoice menu
    private static void invoiceMenu(Scanner sc, InvoiceService is) {
        while (true) {
            System.out.println("\n--- INVOICE MENU ---");
            System.out.println("1. Tạo hóa đơn từ booking");
            System.out.println("2. Xóa hóa đơn");
            System.out.println("3. Tìm hóa đơn");
            System.out.println("4. Hiển thị tất cả hóa đơn");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            String c = sc.nextLine();
            try {
                if (c.equals("1")) {
                    System.out.print("Mã booking: "); String bid = sc.nextLine();
                    Invoice inv = is.createInvoiceFromBooking(bid);
                    if (inv != null) System.out.println("Tạo hóa đơn thành công:\n" + inv);
                    else System.out.println("Tạo hoá đơn thất bại (kiểm tra booking/khách hàng/phòng)");
                } else if (c.equals("2")) {
                    System.out.print("Mã hóa đơn cần xóa: "); String id = sc.nextLine();
                    boolean ok = is.delete(id); System.out.println(ok ? "Đã xóa." : "Không tìm thấy.");
                } else if (c.equals("3")) {
                    System.out.print("Mã hóa đơn: "); String id = sc.nextLine();
                    Invoice inv = is.findById(id);
                    System.out.println(inv == null ? "Không tìm thấy." : inv);
                } else if (c.equals("4")) is.listAll().forEach(System.out::println);
                else if (c.equals("0")) break;
            } catch (Exception ex) { System.out.println("Lỗi: " + ex.getMessage()); }
        }
    }
}
