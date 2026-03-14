package ua.university;

// Базовий доменний виняток (наприклад, AppException) + кілька спеціалізованих.
public class AppException extends RuntimeException {

    public AppException(String message) {
        super(message);
    }

    public AppException(String message, Throwable cause) {
        super(message, cause);
    }
}
