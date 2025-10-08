package karaoke.model;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Room {
    private String id;
    private String name;
    private String type;
    private int capacity;
    private double pricePerHour;
    private String status; // "Trống", "Đang sử dụng", "Bảo trì"

    public Room(String id, String name, String type, int capacity, double pricePerHour, String status) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.capacity = capacity;
        this.pricePerHour = pricePerHour;
        this.status = status;
    }

    // ===================== Getters & Setters =====================
    public String getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public int getCapacity() { return capacity; }
    public double getPricePerHour() { return pricePerHour; }
    public String getStatus() { return status; }

    public void setName(String name) { this.name = name; }
    public void setType(String type) { this.type = type; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public void setPricePerHour(double pricePerHour) { this.pricePerHour = pricePerHour; }
    public void setStatus(String status) { this.status = status; }

    // ===================== Ghi dữ liệu ra file =====================
    public String toFileString() {
        return String.join("|",
                id,
                name,
                type,
                String.valueOf(capacity),
                String.valueOf(pricePerHour),
                status
        );
    }

    // ===================== Đọc dữ liệu từ file (có xử lý ngoại lệ) =====================
    public static Room fromFileString(String line) {
        try {
            String[] p = line.split("\\|", -1);
            if (p.length < 6) {
                throw new InvalidDataFormatException("Không đủ dữ liệu để tạo Room: " + line);
            }

            int capacity;
            double price;

            try {
                capacity = Integer.parseInt(p[3]);
            } catch (NumberFormatException e) {
                throw new InvalidDataFormatException("Dung lượng phòng không hợp lệ: " + p[3]);
            }

            try {
                price = Double.parseDouble(p[4]);
            } catch (NumberFormatException e) {
                throw new InvalidDataFormatException("Giá theo giờ không hợp lệ: " + p[4]);
            }

            return new Room(p[0], p[1], p[2], capacity, price, p[5]);

        } catch (InvalidDataFormatException e) {
            logError("Lỗi dữ liệu phòng: " + e.getMessage(), e);
        } catch (Exception e) {
            logError("Lỗi không xác định khi đọc phòng: " + e.getMessage(), e);
        }
        return null; // nếu lỗi, trả về null thay vì crash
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
        return String.format("%s | %s | %s | %d | %.2f | %s",
                id, name, type, capacity, pricePerHour, status);
    }
}

// ===================== Custom Exception Class =====================
class InvalidDataFormatException extends Exception {
    public InvalidDataFormatException(String message) {
        super(message);
    }
}
