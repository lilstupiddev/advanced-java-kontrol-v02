package ua.university;


import java.util.Optional;

public class OrderService {

    private final OrderFindBy repository;
    private final OrderProcessorTemplate processor;

    public OrderService(OrderFindBy repository, OrderProcessorTemplate processor) {
        this.repository = repository;
        this.processor = processor;
    }

    public void process(Order order) {

        processor.process(order);

        repository.save(order);
    }

    public Optional<Order> findById(String id) {
        return repository.findById(id);
    }
}