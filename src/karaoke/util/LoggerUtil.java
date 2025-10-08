package karaoke.util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

public class LoggerUtil {
    private static final String LOG_FILE = "log.txt";

    public static void logError(String message) {
        System.err.println("[LỖI] " + message); // In ra console
        try (PrintWriter pw = new PrintWriter(new FileWriter(LOG_FILE, true))) {
            pw.println(LocalDateTime.now() + " - ERROR: " + message);
        } catch (IOException e) {
            System.err.println("[LỖI GHI LOG] " + e.getMessage());
        }
    }
}
