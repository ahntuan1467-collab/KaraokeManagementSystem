package karaoke.service;

import karaoke.model.Room;
import java.io.*;
import java.util.*;

public class RoomService {
    private final List<Room> rooms = new ArrayList<>();
    private final String FILE_NAME = "rooms.txt";

    /**
     * Thêm phòng mới vào danh sách (có kiểm tra trùng ID).
     */
    public void addRoom(Room r) {
        if (r == null) {
            System.err.println("❌ Không thể thêm phòng null!");
            return;
        }

        if (findById(r.getId()) != null) {
            System.err.println("⚠️ Phòng với ID " + r.getId() + " đã tồn tại!");
            return;
        }

        rooms.add(r);
        System.out.println("✅ Đã thêm phòng: " + r.getName());
    }

    /**
     * Tìm phòng theo ID.
     */
    public Room findById(String id) {
        for (Room r : rooms) {
            if (r.getId().equalsIgnoreCase(id)) {
                return r;
            }
        }
        return null;
    }

    /**
     * Xóa phòng theo ID.
     */
    public boolean removeRoom(String id) {
        boolean removed = rooms.removeIf(r -> r.getId().equalsIgnoreCase(id));
        if (removed)
            System.out.println("🗑️ Đã xóa phòng có ID: " + id);
        else
            System.err.println("⚠️ Không tìm thấy phòng có ID: " + id);
        return removed;
    }

    /**
     * Trả về toàn bộ danh sách phòng.
     */
    public List<Room> getAllRooms() {
        return rooms;
    }

    /**
     * Đọc dữ liệu phòng từ file (có xử lý lỗi định dạng và IOException).
     */
    public void loadFromFile() {
        rooms.clear();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.err.println("⚠️ File " + FILE_NAME + " chưa tồn tại, sẽ tạo mới khi lưu.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {
                try {
                    String[] p = line.split("\\|"); // đổi sang ký tự '|' để dễ đọc hơn
                    if (p.length != 6) {
                        System.err.println("⚠️ Dòng dữ liệu không hợp lệ: " + line);
                        continue;
                    }

                    Room r = new Room(
                            p[0], p[1], p[2],
                            Integer.parseInt(p[3]),
                            Double.parseDouble(p[4]),
                            p[5]
                    );
                    rooms.add(r);
                    count++;
                } catch (NumberFormatException e) {
                    System.err.println("⚠️ Lỗi chuyển kiểu dữ liệu ở dòng: " + line);
                }
            }
            System.out.println("✅ Đã tải " + count + " phòng từ file " + FILE_NAME);
        } catch (IOException e) {
            System.err.println("❌ Lỗi khi đọc file " + FILE_NAME + ": " + e.getMessage());
        }
    }

    /**
     * Ghi danh sách phòng ra file (có xử lý lỗi ghi file).
     */
    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Room r : rooms) {
                pw.println(String.join("|",
                        r.getId(),
                        r.getName(),
                        r.getType(),
                        String.valueOf(r.getCapacity()),
                        String.valueOf(r.getPricePerHour()),
                        r.getStatus()
                ));
            }
            System.out.println("💾 Đã lưu " + rooms.size() + " phòng vào file " + FILE_NAME);
        } catch (IOException e) {
            System.err.println("❌ Lỗi khi lưu file " + FILE_NAME + ": " + e.getMessage());
        }
    }

    /**
     * Tìm danh sách phòng theo trạng thái ("Trống", "Đang sử dụng", "Bảo trì").
     */
    public List<Room> findByStatus(String status) {
        List<Room> result = new ArrayList<>();
        for (Room r : rooms) {
            if (r.getStatus().equalsIgnoreCase(status)) {
                result.add(r);
            }
        }
        return result;
    }

    /**
     * Tính giá thuê trung bình của tất cả phòng.
     */
    public double getAveragePrice() {
        if (rooms.isEmpty()) return 0.0;
        return rooms.stream().mapToDouble(Room::getPricePerHour).average().orElse(0.0);
    }
}
