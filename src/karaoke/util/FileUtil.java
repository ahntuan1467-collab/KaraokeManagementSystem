package karaoke.util;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileUtil {

    /**
     * Ghi toàn bộ danh sách dòng (overwrite file)
     */
    public static void writeLines(String path, List<String> lines) {
        try {
            Files.write(Paths.get(path), lines);
        } catch (IOException e) {
            System.out.println("❌ Lỗi ghi file: " + e.getMessage());
        }
    }

    /**
     * Đọc file thành List<String>
     */
    public static List<String> readLines(String path) {
        try {
            if (!Files.exists(Paths.get(path))) {
                return new ArrayList<>();
            }
            return Files.readAllLines(Paths.get(path));
        } catch (IOException e) {
            System.out.println("❌ Lỗi đọc file: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Thêm 1 dòng vào cuối file
     */
    public static void appendLine(String path, String line) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path, true))) {
            bw.write(line);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("❌ Lỗi ghi thêm file: " + e.getMessage());
        }
    }
}
