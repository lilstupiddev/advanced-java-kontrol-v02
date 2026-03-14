package ua.university;
import java.util.Optional;

public class OrderFindBy {

    private Order order;

    public void save(Order order) {
        this.order = order;
    }

    public Optional<Order> findById(String id) {

        if (order != null && order.getId().equals(id)) {
            return Optional.of(order);
        }

        return Optional.empty();
    }
}