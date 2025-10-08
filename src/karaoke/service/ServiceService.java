package karaoke.service;

import karaoke.model.Service;
import java.io.*;
import java.util.*;

public class ServiceService {
    private final List<Service> services = new ArrayList<>();
    private static final String FILE_NAME = "services.txt";

    /**
     * 🔹 Thêm dịch vụ mới (có kiểm tra trùng ID)
     */
    public void addService(Service s) {
        if (s == null) {
            System.err.println("❌ Không thể thêm dịch vụ null!");
            return;
        }

        if (findById(s.getId()) != null) {
            System.err.println("⚠️ Dịch vụ với ID " + s.getId() + " đã tồn tại!");
            return;
        }

        services.add(s);
        System.out.println("✅ Đã thêm dịch vụ: " + s.getName());
    }

    /**
     * 🔹 Tìm dịch vụ theo ID
     */
    public Service findById(String id) {
        for (Service s : services) {
            if (s.getId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    /**
     * 🔹 Xóa dịch vụ theo ID
     */
    public boolean removeService(String id) {
        boolean removed = services.removeIf(s -> s.getId().equalsIgnoreCase(id));
        if (removed)
            System.out.println("🗑️ Đã xóa dịch vụ có ID: " + id);
        else
            System.err.println("⚠️ Không tìm thấy dịch vụ có ID: " + id);
        return removed;
    }

    /**
     * 🔹 Trả về danh sách tất cả dịch vụ
     */
    public List<Service> getAllServices() {
        return services;
    }

    /**
     * 🔹 Đọc dữ liệu từ file services.txt (có xử lý ngoại lệ)
     */
    public void loadFromFile() {
        services.clear();
        File f = new File(FILE_NAME);

        if (!f.exists()) {
            System.err.println("⚠️ File " + FILE_NAME + " chưa tồn tại, sẽ tạo mới khi lưu.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {
                try {
                    String[] p = line.split("\\|");
                    if (p.length != 4) {
                        System.err.println("⚠️ Dòng dữ liệu không hợp lệ: " + line);
                        continue;
                    }

                    Service s = new Service(
                            p[0],
                            p[1],
                            Double.parseDouble(p[2]),
                            Integer.parseInt(p[3])
                    );
                    services.add(s);
                    count++;
                } catch (NumberFormatException e) {
                    System.err.println("⚠️ Lỗi dữ liệu số trong dòng: " + line);
                }
            }
            System.out.println("✅ Đã tải " + count + " dịch vụ từ file " + FILE_NAME);
        } catch (IOException e) {
            System.err.println("❌ Lỗi khi đọc file " + FILE_NAME + ": " + e.getMessage());
        }
    }

    /**
     * 🔹 Ghi danh sách dịch vụ ra file services.txt (có xử lý ngoại lệ)
     */
    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Service s : services) {
                pw.println(String.join("|",
                        s.getId(),
                        s.getName(),
                        String.valueOf(s.getPrice()),
                        String.valueOf(s.getQuantity())
                ));
            }
            System.out.println("💾 Đã lưu " + services.size() + " dịch vụ vào file " + FILE_NAME);
        } catch (IOException e) {
            System.err.println("❌ Lỗi khi lưu file " + FILE_NAME + ": " + e.getMessage());
        }
    }

    /**
     * 🔹 Tìm dịch vụ có giá cao nhất
     */
    public Service getMostExpensiveService() {
        return services.stream()
                .max(Comparator.comparingDouble(Service::getPrice))
                .orElse(null);
    }

    /**
     * 🔹 Tính tổng giá trị dịch vụ (price * quantity)
     */
    public double getTotalValue() {
        return services.stream()
                .mapToDouble(s -> s.getPrice() * s.getQuantity())
                .sum();
    }
}
