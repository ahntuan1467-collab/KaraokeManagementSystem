package karaoke.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Booking {
    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private String id;
    private String customerId;
    private String roomId;
    private LocalDateTime start;
    private LocalDateTime end;
    private double totalPrice; // Tổng tiền

    public Booking(String id, String customerId, String roomId, LocalDateTime start, LocalDateTime end, double totalPrice) {
        this.id = id;
        this.customerId = customerId;
        this.roomId = roomId;
        this.start = start;
        this.end = end;
        this.totalPrice = totalPrice;
    }

    // getters/setters
    public String getId() { return id; }
    public String getCustomerId() { return customerId; }
    public String getRoomId() { return roomId; }
    public LocalDateTime getStart() { return start; }
    public LocalDateTime getEnd() { return end; }
    public double getTotalPrice() { return totalPrice; }

    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }
    public void setStart(LocalDateTime start) { this.start = start; }
    public void setEnd(LocalDateTime end) { this.end = end; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    // 🔹 Thêm alias tương thích với Main.java
    public double getTotal() {
        return totalPrice;
    }

    public void setTotal(double total) {
        this.totalPrice = total;
    }

    public String toFileString() {
        return String.join("|", id, customerId, roomId, start.format(F), end.format(F), String.valueOf(totalPrice));
    }

    public static Booking fromFileString(String line) {
        String[] p = line.split("\\|");
        return new Booking(p[0], p[1], p[2], LocalDateTime.parse(p[3], F), LocalDateTime.parse(p[4], F), Double.parseDouble(p[5]));
    }

    @Override
    public String toString() {
        return String.format("%s | KH: %s | Phòng: %s | %s -> %s | Tổng tiền: %.0f",
                id, customerId, roomId, start.format(F), end.format(F), totalPrice);
    }
}
