package karaoke.util;

import karaoke.model.Booking;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ActionLogger {
    private static final String LOG_DIR = "logs";
    private static final String LOG_FILE = LOG_DIR + "/actions.log";

    // Ghi log thao tác của người dùng
    public static void log(String username, String action) {
        try {
            File dir = new File(LOG_DIR);
            if (!dir.exists()) dir.mkdirs();

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            FileWriter writer = new FileWriter(LOG_FILE, true);
            writer.write("[" + timestamp + "] User " + username + " " + action + "\n");
            writer.close();

        } catch (IOException e) {
            System.err.println("❌ Lỗi ghi log: " + e.getMessage());
        }
    }

    // Ghi log lỗi
    public static void logError(String message) {
        try {
            File dir = new File(LOG_DIR);
            if (!dir.exists()) dir.mkdirs();

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            FileWriter writer = new FileWriter(LOG_FILE, true);
            writer.write("[" + timestamp + "] ❌ ERROR: " + message + "\n");
            writer.close();

        } catch (IOException e) {
            System.err.println("❌ Lỗi khi ghi log lỗi: " + e.getMessage());
        }
    }

    public static class Invoice {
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
}
