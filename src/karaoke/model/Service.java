package karaoke.model;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Service {
    private String id;
    private String name;
    private double price;
    private int quantity;

    public Service(String id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // ===================== GETTER / SETTER =====================
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    // ===================== Ghi dữ liệu ra file =====================
    public String toFileString() {
        return String.join("|", id, name, String.valueOf(price), String.valueOf(quantity));
    }

    // ===================== Đọc dữ liệu từ file (có xử lý ngoại lệ) =====================
    public static Service fromFileString(String line) {
        try {
            String[] p = line.split("\\|", -1);
            if (p.length < 4) {
                throw new InvalidServiceDataException("Không đủ dữ liệu để tạo Service: " + line);
            }

            double price;
            int quantity;

            try {
                price = Double.parseDouble(p[2]);
            } catch (NumberFormatException e) {
                throw new InvalidServiceDataException("Giá dịch vụ không hợp lệ: " + p[2]);
            }

            try {
                quantity = Integer.parseInt(p[3]);
            } catch (NumberFormatException e) {
                throw new InvalidServiceDataException("Số lượng không hợp lệ: " + p[3]);
            }

            return new Service(p[0], p[1], price, quantity);

        } catch (InvalidServiceDataException e) {
            logError("Lỗi dữ liệu dịch vụ: " + e.getMessage(), e);
        } catch (Exception e) {
            logError("Lỗi không xác định khi đọc Service: " + e.getMessage(), e);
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
        return String.format("%s | %s | %.2f | %d", id, name, price, quantity);
    }
}

// ===================== Custom Exception Class =====================
class InvalidServiceDataException extends Exception {
    public InvalidServiceDataException(String message) {
        super(message);
    }
}
