package karaoke.service;

import karaoke.model.Invoice;
import java.io.*;
import java.util.*;

public class InvoiceService {
    private final List<Invoice> invoices = new ArrayList<>();
    private final String FILE_NAME = "invoices.txt";

    /**
     * Thêm hóa đơn mới – có kiểm tra trùng ID.
     */
    public void addInvoice(Invoice i) {
        if (i == null) {
            System.err.println("❌ Không thể thêm hóa đơn null!");
            return;
        }

        if (findById(i.getId()) != null) {
            System.err.println("⚠️ Hóa đơn với ID " + i.getId() + " đã tồn tại!");
            return;
        }

        invoices.add(i);
        System.out.println("✅ Đã thêm hóa đơn: " + i.getId());
    }

    /**
     * Tìm hóa đơn theo ID.
     */
    public Invoice findById(String id) {
        for (Invoice i : invoices) {
            if (i.getId().equalsIgnoreCase(id)) {
                return i;
            }
        }
        return null;
    }

    /**
     * Xóa hóa đơn theo ID.
     */
    public boolean removeInvoice(String id) {
        boolean removed = invoices.removeIf(i -> i.getId().equalsIgnoreCase(id));
        if (removed)
            System.out.println("🗑️ Đã xóa hóa đơn " + id);
        else
            System.err.println("❌ Không tìm thấy hóa đơn với ID " + id);
        return removed;
    }

    /**
     * Trả về toàn bộ danh sách hóa đơn.
     */
    public List<Invoice> getAllInvoices() {
        return invoices;
    }

    /**
     * Đọc danh sách hóa đơn từ file.
     * Có xử lý lỗi file không tồn tại hoặc dữ liệu sai định dạng.
     */
    public void loadFromFile() {
        invoices.clear(); // tránh nhân đôi dữ liệu
        File f = new File(FILE_NAME);

        if (!f.exists()) {
            System.err.println("⚠️ File " + FILE_NAME + " chưa tồn tại, tạo file mới khi lưu.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {
                try {
                    String[] p = line.split("\\|");
                    if (p.length != 6) {
                        System.err.println("⚠️ Dòng dữ liệu sai định dạng: " + line);
                        continue;
                    }

                    Invoice inv = new Invoice(
                            p[0], p[1],
                            Double.parseDouble(p[2]),
                            Double.parseDouble(p[3]),
                            Double.parseDouble(p[4]),
                            Double.parseDouble(p[5])
                    );
                    invoices.add(inv);
                    count++;
                } catch (NumberFormatException e) {
                    System.err.println("⚠️ Lỗi khi đọc dòng: " + line + " → " + e.getMessage());
                }
            }
            System.out.println("✅ Đã tải " + count + " hóa đơn từ file.");
        } catch (IOException e) {
            System.err.println("❌ Lỗi đọc file " + FILE_NAME + ": " + e.getMessage());
        }
    }

    /**
     * Ghi danh sách hóa đơn ra file.
     * Có xử lý lỗi ghi file.
     */
    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Invoice i : invoices) {
                pw.println(String.join("|",
                        i.getId(),
                        i.getBookingId(),
                        String.valueOf(i.getRoomCost()),
                        String.valueOf(i.getServiceCost()),
                        String.valueOf(i.getDiscountPercent()),
                        String.valueOf(i.getTotal())
                ));
            }
            System.out.println("💾 Đã lưu " + invoices.size() + " hóa đơn vào file " + FILE_NAME);
        } catch (IOException e) {
            System.err.println("❌ Lỗi khi lưu file " + FILE_NAME + ": " + e.getMessage());
        }
    }

    /**
     * Tính tổng doanh thu từ tất cả hóa đơn.
     */
    public double getTotalRevenue() {
        return invoices.stream().mapToDouble(Invoice::getTotal).sum();
    }

    /**
     * Tìm hóa đơn theo mã booking.
     */
    public List<Invoice> findByBooking(String bookingId) {
        List<Invoice> result = new ArrayList<>();
        for (Invoice i : invoices) {
            if (i.getBookingId().equalsIgnoreCase(bookingId)) {
                result.add(i);
            }
        }
        return result;
    }
}
