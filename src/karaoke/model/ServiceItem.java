package karaoke.model;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ServiceItem {
    private String id;
    private String bookingId;
    private String name;
    private int quantity;
    private double unitPrice;

    public ServiceItem(String id, String bookingId, String name, int quantity, double unitPrice) {
        this.id = id;
        this.bookingId = bookingId;
        this.name = name;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    // ===================== GETTER / SETTER =====================
    public String getId() { return id; }
    public String getBookingId() { return bookingId; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }
    public double getTotal() { return quantity * unitPrice; }

    public void setBookingId(String bookingId) { this.bookingId = bookingId; }
    public void setName(String name) { this.name = name; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    // ===================== Ghi dữ liệu ra file =====================
    public String toFileString() {
        return String.join("|",
                id,
                bookingId,
                name,
                String.valueOf(quantity),
                String.valueOf(unitPrice)
        );
    }

    // ===================== Đọc dữ liệu từ file (có try–catch–log) =====================
    public static ServiceItem fromFileString(String line) {
        try {
            String[] p = line.split("\\|", -1);
            if (p.length < 5) {
                throw new InvalidServiceItemException("Không đủ dữ liệu để tạo ServiceItem: " + line);
            }

            int quantity;
            double unitPrice;

            try {
                quantity = Integer.parseInt(p[3]);
            } catch (NumberFormatException e) {
                throw new InvalidServiceItemException("Số lượng không hợp lệ: " + p[3]);
            }

            try {
                unitPrice = Double.parseDouble(p[4]);
            } catch (NumberFormatException e) {
                throw new InvalidServiceItemException("Đơn giá không hợp lệ: " + p[4]);
            }

            return new ServiceItem(p[0], p[1], p[2], quantity, unitPrice);

        } catch (InvalidServiceItemException e) {
            logError("Lỗi dữ liệu ServiceItem: " + e.getMessage(), e);
        } catch (Exception e) {
            logError("Lỗi không xác định khi đọc ServiceItem: " + e.getMessage(), e);
        }
        return null;
    }

    // ===================== Ghi log lỗi =====================
    private static void logError(String message, Exception e) {
        System.err.println(message);
        try (PrintWriter pw = new PrintWriter(new FileWriter("error.log", true))) {
            pw.println("[ERROR] " + message);
            e.printStackTrace(pw);
        } catch (IOException ioEx) {
            System.err.println("Không thể ghi log: " + ioEx.getMessage());
        }
    }

    @Override
    public String toString() {
        return String.format("%s | booking:%s | %s x%d @%.2f = %.2f",
                id, bookingId, name, quantity, unitPrice, getTotal());
    }
}

// ===================== Custom Exception Class =====================
class InvalidServiceItemException extends Exception {
    public InvalidServiceItemException(String message) {
        super(message);
    }
}
