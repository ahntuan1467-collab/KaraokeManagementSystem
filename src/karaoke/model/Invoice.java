package karaoke.model;

import karaoke.model.Booking;

public class Invoice {
    private String invoiceId;
    private Booking booking;
    private double totalAmount;

    public Invoice(String invoiceId, Booking booking, double totalAmount) {
        this.invoiceId = invoiceId;
        this.booking = booking;
        this.totalAmount = totalAmount;
    }

    public String getId() {
        return invoiceId;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "invoiceId='" + invoiceId + '\'' +
                ", booking=" + booking +
                ", totalAmount=" + totalAmount +
                '}';
    }
}
