package ua.university;
// Коли замовлення OutOfStock
public class OutException extends AppException {

    public OutException(String message) {
        super(message);
    }
}