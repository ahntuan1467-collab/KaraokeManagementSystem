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

    public Booking(String id, String customerId, String roomId, LocalDateTime start, LocalDateTime end) {
        this.id = id; this.customerId = customerId; this.roomId = roomId; this.start = start; this.end = end;
    }

    // getters/setters
    public String getId() { return id; }
    public String getCustomerId() { return customerId; }
    public String getRoomId() { return roomId; }
    public LocalDateTime getStart() { return start; }
    public LocalDateTime getEnd() { return end; }

    public String toFileString() {
        return String.join("|", id, customerId, roomId, start.format(F), end.format(F));
    }

    public static Booking fromFileString(String line) {
        String[] p = line.split("\\|");
        return new Booking(p[0], p[1], p[2], LocalDateTime.parse(p[3], F), LocalDateTime.parse(p[4], F));
    }

    @Override
    public String toString() {
        return String.format("%s | customer:%s | room:%s | %s -> %s", id, customerId, roomId, start.format(F), end.format(F));
    }
}
