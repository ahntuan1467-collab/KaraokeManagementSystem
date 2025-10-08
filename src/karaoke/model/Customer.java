package karaoke.model;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Customer {
    private String id;
    private String name;
    private String phone;
    private String cardType;
    private double discountPercent; // 0-100
    private String note;

    public Customer(String id, String name, String phone, String cardType, double discountPercent, String note) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.cardType = cardType;
        this.discountPercent = discountPercent;
        this.note = note;
    }

    // ===================== Getters & Setters =====================
    public String getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getCardType() { return cardType; }
    public double getDiscountPercent() { return discountPercent; }
    public String getNote() { return note; }

    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setCardType(String cardType) { this.cardType = cardType; }
    public void setDiscountPercent(double discountPercent) { this.discountPercent = discountPercent; }
    public void setNote(String note) { this.note = note; }

    // ===================== File Utilities =====================
    public String toFileString() {
        return String.join("|",
                id,
                name,
                phone,
                cardType,
                String.valueOf(discountPercent),
                note == null ? "" : note
        );
    }

    public static Customer fromFileString(String line) {
        try {
            String[] p = line.split("\\|", -1);
            if (p.length < 5) {
                throw new InvalidDataFormatException("Không đủ dữ liệu để tạo Customer: " + line);
            }

            double discount = 0;
            try {
                discount = Double.parseDouble(p[4]);
            } catch (NumberFormatException e) {
                throw new InvalidDataFormatException("Sai định dạng phần trăm giảm giá: " + p[4]);
            }

            String note = (p.length > 5) ? p[5] : "";
            return new Customer(p[0], p[1], p[2], p[3], discount, note);

        } catch (InvalidDataFormatException e) {
            logError("Lỗi dữ liệu khách hàng: " + e.getMessage(), e);
        } catch (Exception e) {
            logError("Lỗi không xác định khi đọc khách hàng: " + e.getMessage(), e);
        }
        return null; // nếu lỗi, trả về null để tránh crash
    }

    // ===================== Logging =====================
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
        return String.format("%s | %s | %s | %s | %.2f%% | %s",
                id, name, phone, cardType, discountPercent, note);
    }
}

