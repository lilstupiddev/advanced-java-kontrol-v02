package ua.university;

public class DefaultProcess extends OrderProcessorTemplate {

    private final PaymentMethod paymentMethod;

    public DefaultProcess(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Override
    protected void validate(Order order) {

        if (order.getItems().length > 10) {
            throw new AmountException("Max 10 items allowed");
        }
    }

    @Override
    protected void reserveStock(Order order) {

        if (order.getItems().length == 0) {
            throw new OutException("замовлення наразі недоступне");
        }

        System.out.println("Замовлення доступне");
    }

    @Override
    protected void pay(Order order) {

        double total = 0;

        for (var item : order.getItems()) {
            total += item.totalPrice();
        }

        if (total > 10000) {
            total *= 0.95; // знижка 5%
        }

        paymentMethod.pay(total);

        order.setStatus(OrderState.PAID);
    }
}