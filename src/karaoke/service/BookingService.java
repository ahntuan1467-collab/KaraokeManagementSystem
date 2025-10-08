package karaoke.service;

import karaoke.model.Booking;
import karaoke.exception.CustomException;
import karaoke.util.ExceptionUtil;

import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

public class BookingService {
    private final List<Booking> bookings = new ArrayList<>();
    private static final String FILE_NAME = "bookings.txt";

    // Thêm đặt phòng
    public void addBooking(Booking b) throws CustomException {
        try {
            if (b == null) {
                throw new CustomException("Booking không được null!");
            }
            bookings.add(b);
        } catch (CustomException e) {
            ExceptionUtil.handle(e);
            throw e; // ném lại để lớp gọi có thể xử lý
        } catch (Exception e) {
            ExceptionUtil.handle(e);
            throw new CustomException("Lỗi khi thêm đặt phòng!", e);
        }
    }

    // Tìm theo ID
    public Booking findById(String id) throws CustomException {
        try {
            if (id == null || id.isEmpty()) {
                throw new CustomException("Mã đặt phòng không hợp lệ!");
            }
            for (Booking b : bookings) {
                if (b.getId().equalsIgnoreCase(id)) return b;
            }
            throw new CustomException("Không tìm thấy đặt phòng với ID: " + id);
        } catch (CustomException e) {
            ExceptionUtil.handle(e);
            throw e;
        } catch (Exception e) {
            ExceptionUtil.handle(e);
            throw new CustomException("Lỗi khi tìm đặt phòng!", e);
        }
    }

    // Xóa đặt phòng
    public boolean removeBooking(String id) throws CustomException {
        try {
            if (id == null || id.isEmpty()) {
                throw new CustomException("Mã đặt phòng không hợp lệ!");
            }
            boolean removed = bookings.removeIf(b -> b.getId().equalsIgnoreCase(id));
            if (!removed) {
                throw new CustomException("Không tìm thấy đặt phòng để xóa!");
            }
            return true;
        } catch (CustomException e) {
            ExceptionUtil.handle(e);
            throw e;
        } catch (Exception e) {
            ExceptionUtil.handle(e);
            throw new CustomException("Lỗi khi xóa đặt phòng!", e);
        }
    }

    // Lấy toàn bộ danh sách
    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings); // trả bản sao để tránh sửa trực tiếp danh sách
    }

    // Đọc dữ liệu từ file
    public void loadFromFile() throws CustomException {
        File f = new File(FILE_NAME);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            bookings.clear(); // tránh load trùng dữ liệu
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 6) {
                    try {
                        bookings.add(new Booking(
                                p[0], p[1], p[2],
                                LocalDateTime.parse(p[3]),
                                LocalDateTime.parse(p[4]),
                                Double.parseDouble(p[5])
                        ));
                    } catch (Exception ex) {
                        ExceptionUtil.handle(ex);
                        System.err.println("⚠️ Bỏ qua dòng lỗi trong file: " + line);
                    }
                }
            }
        } catch (IOException e) {
            ExceptionUtil.handle(e);
            throw new CustomException("Lỗi khi đọc file bookings.txt!", e);
        }
    }

    // Ghi dữ liệu ra file
    public void saveToFile() throws CustomException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Booking b : bookings) {
                pw.println(String.join(",",
                        b.getId(),
                        b.getCustomerId(),
                        b.getRoomId(),
                        b.getStart().toString(),
                        b.getEnd().toString(),
                        String.valueOf(b.getTotalPrice())
                ));
            }
        } catch (IOException e) {
            ExceptionUtil.handle(e);
            throw new CustomException("Lỗi khi ghi file bookings.txt!", e);
        }
    }
}
