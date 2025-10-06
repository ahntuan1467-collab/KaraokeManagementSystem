package karaoke.model;

public class Room {
    private String id;
    private String name;
    private String type;
    private int capacity;
    private double pricePerHour;
    private String status; // "Trống", "Đang sử dụng", "Bảo trì"

    public Room(String id, String name, String type, int capacity, double pricePerHour, String status) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.capacity = capacity;
        this.pricePerHour = pricePerHour;
        this.status = status;
    }

    // getters / setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public int getCapacity() { return capacity; }
    public double getPricePerHour() { return pricePerHour; }
    public String getStatus() { return status; }

    public void setName(String name) { this.name = name; }
    public void setType(String type) { this.type = type; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public void setPricePerHour(double pricePerHour) { this.pricePerHour = pricePerHour; }
    public void setStatus(String status) { this.status = status; }

    public String toFileString() {
        return String.join("|", id, name, type, String.valueOf(capacity), String.valueOf(pricePerHour), status);
    }

    public static Room fromFileString(String line) {
        String[] p = line.split("\\|");
        return new Room(p[0], p[1], p[2], Integer.parseInt(p[3]), Double.parseDouble(p[4]), p[5]);
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | %d | %.2f | %s", id, name, type, capacity, pricePerHour, status);
    }
}
