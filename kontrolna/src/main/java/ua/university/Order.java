package ua.university;
import java.util.UUID;

public class Order {

    private final String id;
    private final OrderItem[] items;
    private OrderState status;

    public Order(OrderItem[] items) {
        this(UUID.randomUUID().toString(), items);
    }

    public Order(String id, OrderItem[] items) {
        this.id = id;
        this.items = items.clone(); // defensive copy
        this.status = OrderState.NEW;
    }

    public String getId() {
        return id;
    }


    // Показати роботу з масивом (наприклад, OrderItem[]) і defensive copy.
    public OrderItem[] getItems() {
        return items.clone(); // defensive copy
    }


    public OrderState getStatus() {
        return status;
    }

    public void setStatus(OrderState status) {
        this.status = status;
    }
}