package karaoke.model;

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
        this.id = id; this.bookingId = bookingId; this.roomCost = roomCost; this.serviceCost = serviceCost;
        this.discountPercent = discountPercent; this.total = total; this.createdAt = LocalDateTime.now().format(F);
    }

    // getters
    public String getId() { return id; }
    public String getBookingId() { return bookingId; }
    public double getRoomCost() { return roomCost; }
    public double getServiceCost() { return serviceCost; }
    public double getDiscountPercent() { return discountPercent; }
    public double getTotal() { return total; }
    public String getCreatedAt() { return createdAt; }

    public String toFileString() {
        return String.join("|", id, bookingId, String.valueOf(roomCost), String.valueOf(serviceCost),
                String.valueOf(discountPercent), String.valueOf(total), createdAt);
    }

    public static Invoice fromFileString(String line) {
        String[] p = line.split("\\|");
        Invoice inv = new Invoice(p[0], p[1], Double.parseDouble(p[2]), Double.parseDouble(p[3]),
                Double.parseDouble(p[4]), Double.parseDouble(p[5]));
        // override createdAt
        // careful: constructor set createdAt = now; we set to file value:
        // use reflection or a setter - simple assign:
        inv.createdAt = p[6];
        return inv;
    }

    @Override
    public String toString() {
        return String.format("%s | booking:%s | room:%.2f | service:%.2f | discount:%.2f%% | total:%.2f | %s",
                id, bookingId, roomCost, serviceCost, discountPercent, total, createdAt);
    }
}
