package karaoke.util;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogHelper {
    private static final String LOG_FILE = "user_actions.txt";

    public static void logAction(String action) {
        try (FileWriter writer = new FileWriter(LOG_FILE, true)) {
            String time = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            writer.write("[" + time + "] " + action + "\n");
        } catch (IOException e) {
            System.out.println("Lỗi khi ghi log: " + e.getMessage());
        }
    }
}
