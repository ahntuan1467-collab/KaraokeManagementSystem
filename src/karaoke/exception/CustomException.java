package karaoke.exception;

/**
 * Custom exception cho toàn bộ hệ thống Karaoke.
 * Kế thừa RuntimeException để không cần bắt buộc try-catch ở mọi nơi.
 */
public class CustomException extends RuntimeException {
    public CustomException(String message) {
        super(message);
    }

    public CustomException(String message, Throwable cause) {
        super(message, cause);
    }
}
