package karaoke.model;

public class Customer {
    private String id;
    private String name;
    private String phone;
    private String cardType;
    private double discountPercent; // 0-100
    private String note;

    public Customer(String id, String name, String phone, String cardType, double discountPercent, String note) {
        this.id = id; this.name = name; this.phone = phone; this.cardType = cardType;
        this.discountPercent = discountPercent; this.note = note;
    }

    // getters / setters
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

    public String toFileString() {
        return String.join("|", id, name, phone, cardType, String.valueOf(discountPercent), note == null ? "" : note);
    }

    public static Customer fromFileString(String line) {
        String[] p = line.split("\\|", -1);
        return new Customer(p[0], p[1], p[2], p[3], Double.parseDouble(p[4]), p.length>5 ? p[5] : "");
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | %s | %.2f%% | %s", id, name, phone, cardType, discountPercent, note);
    }
}
