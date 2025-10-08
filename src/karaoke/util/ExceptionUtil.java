package karaoke.util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Lớp tiện ích để xử lý và ghi log lỗi cho toàn hệ thống.
 * - In lỗi ra console (System.err)
 * - Ghi lỗi vào file logs/error.log
 */
public class ExceptionUtil {

    private static final String LOG_FILE = "logs/error.log";

    public static void handle(Exception e) {
        try {
            // 1️⃣ In lỗi ra console
            System.err.println("⚠️ [ERROR] " + e.getMessage());
            e.printStackTrace(System.err);

            // 2️⃣ Ghi log vào file
            writeLogToFile(e);

        } catch (Exception ex) {
            System.err.println("❌ Lỗi khi ghi log: " + ex.getMessage());
        }
    }

    private static void writeLogToFile(Exception e) {
        try {
            // Tạo thư mục logs nếu chưa có
            java.nio.file.Files.createDirectories(java.nio.file.Paths.get("logs"));

            try (FileWriter fw = new FileWriter(LOG_FILE, true);
                 PrintWriter pw = new PrintWriter(fw)) {

                pw.println("--------------------------------------------------");
                pw.println("⏰ Thời gian: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                pw.println("🔹 Loại lỗi: " + e.getClass().getName());
                pw.println("🔸 Thông điệp: " + e.getMessage());
                pw.println("🔻 Stacktrace:");
                e.printStackTrace(pw);
                pw.println();
            }
        } catch (IOException ioException) {
            System.err.println("❌ Không thể ghi log lỗi: " + ioException.getMessage());
        }
    }
}
