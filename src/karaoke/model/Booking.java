package karaoke.model;

import karaoke.exception.CustomException;
import karaoke.util.LoggerUtil;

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

    public Booking(String id, String customerId, String roomId,
                   LocalDateTime start, LocalDateTime end, double totalPrice) {
        this.id = id;
        this.customerId = customerId;
        this.roomId = roomId;
        this.start = start;
        this.end = end;
        this.totalPrice = totalPrice;
    }

    // ✅ Getters / Setters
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

    // 🔹 Alias tương thích với Main.java
    public double getTotal() { return totalPrice; }
    public void setTotal(double total) { this.totalPrice = total; }

    // ✅ Ghi ra file (có xử lý ngoại lệ)
    public String toFileString() {
        try {
            return String.join("|",
                    id,
                    customerId,
                    roomId,
                    start.format(F),
                    end.format(F),
                    String.valueOf(totalPrice)
            );
        } catch (Exception e) {
            LoggerUtil.logError("Lỗi khi chuyển Booking sang chuỗi file: " + e.getMessage());
            System.err.println("❌ Lỗi khi chuyển Booking sang chuỗi file: " + e.getMessage());
            return "";
        }
    }

    // ✅ Đọc từ file (có try-catch + throw + log)
    public static Booking fromFileString(String line) throws CustomException {
        try {
            if (line == null || line.trim().isEmpty()) {
                throw new CustomException("Dòng dữ liệu booking trống");
            }

            String[] p = line.split("\\|");
            if (p.length < 6) {
                throw new CustomException("Dòng dữ liệu booking không hợp lệ: " + line);
            }

            return new Booking(
                    p[0],
                    p[1],
                    p[2],
                    LocalDateTime.parse(p[3], F),
                    LocalDateTime.parse(p[4], F),
                    Double.parseDouble(p[5])
            );
        } catch (NumberFormatException e) {
            LoggerUtil.logError("Lỗi định dạng số trong Booking: " + e.getMessage());
            throw new CustomException("Sai định dạng số trong Booking", e);
        } catch (CustomException e) {
            LoggerUtil.logError("Lỗi dữ liệu Booking: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            LoggerUtil.logError("Lỗi không xác định khi đọc Booking: " + e.getMessage());
            throw new CustomException("Lỗi không xác định khi đọc Booking", e);
        }
    }

    @Override
    public String toString() {
        try {
            return String.format(
                    "%s | KH: %s | Phòng: %s | %s -> %s | Tổng tiền: %.0f",
                    id, customerId, roomId, start.format(F), end.format(F), totalPrice
            );
        } catch (Exception e) {
            LoggerUtil.logError("Lỗi khi hiển thị thông tin Booking: " + e.getMessage());
            return "[Lỗi hiển thị Booking]";
        }
    }
}
