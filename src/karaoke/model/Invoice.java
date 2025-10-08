package karaoke.model;

import karaoke.exception.CustomException;
import karaoke.util.LoggerUtil;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Invoice {
    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private String id;
    private String bookingId;
    private double roomCost;
    private double serviceCost;
    private double discountPercent; // applied to subtotal
    private double total;
    private String createdAt;

    public Invoice(String id, String bookingId, double roomCost, double serviceCost, double discountPercent, double total) {
        this.id = id;
        this.bookingId = bookingId;
        this.roomCost = roomCost;
        this.serviceCost = serviceCost;
        this.discountPercent = discountPercent;
        this.total = total;
        this.createdAt = LocalDateTime.now().format(F);
    }

    // ✅ Getters
    public String getId() { return id; }
    public String getBookingId() { return bookingId; }
    public double getRoomCost() { return roomCost; }
    public double getServiceCost() { return serviceCost; }
    public double getDiscountPercent() { return discountPercent; }
    public double getTotal() { return total; }
    public String getCreatedAt() { return createdAt; }

    // ✅ Setters
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }
    public void setRoomCost(double roomCost) { this.roomCost = roomCost; }
    public void setServiceCost(double serviceCost) { this.serviceCost = serviceCost; }
    public void setDiscountPercent(double discountPercent) { this.discountPercent = discountPercent; }
    public void setTotal(double total) { this.total = total; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    // ✅ Ghi ra file (có xử lý ngoại lệ)
    public String toFileString() {
        try {
            return String.join("|",
                    id,
                    bookingId,
                    String.valueOf(roomCost),
                    String.valueOf(serviceCost),
                    String.valueOf(discountPercent),
                    String.valueOf(total),
                    createdAt);
        } catch (Exception e) {
            LoggerUtil.logError("Lỗi khi chuyển Invoice sang chuỗi file: " + e.getMessage());
            System.err.println("❌ Lỗi khi chuyển Invoice sang chuỗi file: " + e.getMessage());
            return "";
        }
    }

    // ✅ Đọc từ file (có try-catch + log)
    public static Invoice fromFileString(String line) throws CustomException {
        try {
            if (line == null || line.trim().isEmpty()) {
                throw new CustomException("Dòng dữ liệu hóa đơn trống");
            }

            String[] p = line.split("\\|");
            if (p.length < 6) {
                throw new CustomException("Dòng dữ liệu hóa đơn không hợp lệ: " + line);
            }

            Invoice inv = new Invoice(
                    p[0],
                    p[1],
                    Double.parseDouble(p[2]),
                    Double.parseDouble(p[3]),
                    Double.parseDouble(p[4]),
                    Double.parseDouble(p[5])
            );

            inv.setCreatedAt(p.length > 6 ? p[6] : LocalDateTime.now().format(F));
            return inv;
        } catch (NumberFormatException e) {
            LoggerUtil.logError("Lỗi định dạng số trong file Invoice: " + e.getMessage());
            throw new CustomException("Sai định dạng số trong dữ liệu hóa đơn", e);
        } catch (CustomException e) {
            LoggerUtil.logError("Lỗi dữ liệu hóa đơn: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            LoggerUtil.logError("Lỗi không xác định khi đọc Invoice: " + e.getMessage());
            throw new CustomException("Lỗi không xác định khi đọc Invoice", e);
        }
    }

    @Override
    public String toString() {
        try {
            return String.format("%s | booking:%s | room:%.2f | service:%.2f | discount:%.2f%% | total:%.2f | %s",
                    id, bookingId, roomCost, serviceCost, discountPercent, total, createdAt);
        } catch (Exception e) {
            LoggerUtil.logError("Lỗi khi hiển thị thông tin Invoice: " + e.getMessage());
            return "[Lỗi hiển thị hóa đơn]";
        }
    }
}
