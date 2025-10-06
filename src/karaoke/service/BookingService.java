package karaoke.service;

import karaoke.model.Booking;
import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

public class BookingService {
    private List<Booking> bookings = new ArrayList<>();

    public void addBooking(Booking b) { bookings.add(b); }

    public Booking findById(String id) {
        for (Booking b : bookings) {
            if (b.getId().equalsIgnoreCase(id)) return b;
        }
        return null;
    }

    public boolean removeBooking(String id) {
        return bookings.removeIf(b -> b.getId().equalsIgnoreCase(id));
    }

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public void loadFromFile() {
        File f = new File("bookings.txt");
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 6)
                    bookings.add(new Booking(
                            p[0], p[1], p[2],
                            LocalDateTime.parse(p[3]),
                            LocalDateTime.parse(p[4]),
                            Double.parseDouble(p[5])
                    ));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("bookings.txt"))) {
            for (Booking b : bookings) {
                pw.println(String.join(",",
                        b.getId(),
                        b.getCustomerId(),
                        b.getRoomId(),
                        b.getStart().toString(),
                        b.getEnd().toString(),
                        String.valueOf(b.getTotalPrice()) // ✅ SỬA LẠI Ở ĐÂY
                ));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
