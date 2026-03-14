package ua.university;

public class Main {

    public static void main(String[] args) {

        OrderItem[] items = {
                new OrderItem("1", 20, 1000),
                new OrderItem("2", 1, 500)
        };

        Order order = new Order(items);

        PaymentMethod payment = new CardPayment();

        OrderProcessorTemplate processor = new DefaultProcess(payment);

        OrderFindBy repository = new OrderFindBy();

        OrderService service = new OrderService(repository, processor);

        service.process(order);

        System.out.println("Стан вашого замовлення: " + order.getStatus());
    }
}