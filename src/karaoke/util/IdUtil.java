package karaoke.util;

import java.util.UUID;

public class IdUtil {

    // Sinh ID duy nhất (UUID)
    public static String generateUniqueId() {
        return UUID.randomUUID().toString();
    }

    // Sinh ID với prefix (ví dụ: USER_12345)
    public static String generateIdWithPrefix(String prefix) {
        return prefix + "_" + System.currentTimeMillis();
    }

    // Alias cho generateIdWithPrefix
    public static String genId(String prefix) {
        return generateIdWithPrefix(prefix);
    }
}
