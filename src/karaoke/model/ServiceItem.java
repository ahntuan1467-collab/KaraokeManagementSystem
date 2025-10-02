package karaoke.model;

public class ServiceItem {
    private String id;
    private String bookingId;
    private String name;
    private int quantity;
    private double unitPrice;

    public ServiceItem(String id, String bookingId, String name, int quantity, double unitPrice) {
        this.id = id; this.bookingId = bookingId; this.name = name; this.quantity = quantity; this.unitPrice = unitPrice;
    }

    public String getId() { return id; }
    public String getBookingId() { return bookingId; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }
    public double getTotal() { return quantity * unitPrice; }

    public String toFileString() {
        return String.join("|", id, bookingId, name, String.valueOf(quantity), String.valueOf(unitPrice));
    }

    public static ServiceItem fromFileString(String line) {
        String[] p = line.split("\\|");
        return new ServiceItem(p[0], p[1], p[2], Integer.parseInt(p[3]), Double.parseDouble(p[4]));
    }

    @Override
    public String toString() {
        return String.format("%s | booking:%s | %s x%d @%.2f = %.2f", id, bookingId, name, quantity, unitPrice, getTotal());
    }
}
