package ua.university;
import ua.university.Order;
//Інтерфейси + щонайменше один абстрактний клас + Template Method.
//Рекомендована форма: abstract class OrderProcessorTemplate з final process(...).

public abstract class OrderProcessorTemplate {

    public final void process(Order order) {

        validate(order);
        reserveStock(order);
        calculate(order);
        pay(order);
        complete(order);
    }

    protected abstract void validate(Order order);

    protected abstract void reserveStock(Order order);

    protected abstract void pay(Order order);

    protected void calculate(Order order) {}

    protected void complete(Order order) {
        System.out.println("Замовлення виконано");
    }
}