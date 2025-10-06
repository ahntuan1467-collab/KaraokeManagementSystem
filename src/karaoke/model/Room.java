package karaoke.model;

public class Room {
    private String id;
    private String name;
    private String type;
    private double pricePerHour;
    private boolean isAvailable;

    public Room(String id, String name, String type, double pricePerHour, boolean isAvailable) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.pricePerHour = pricePerHour;
        this.isAvailable = isAvailable;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public double getPricePerHour() { return pricePerHour; }
    public boolean isAvailable() { return isAvailable; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + type + " | " + pricePerHour + " | " + (isAvailable ? "Trống" : "Đang sử dụng");
    }
}
