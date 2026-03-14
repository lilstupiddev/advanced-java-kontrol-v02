package ua.university;
import ua.university.PaymentException;

public class CardPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {

        if (amount > 25000) {
            throw new PaymentException("Card payment не дозволяє суму, більшу за 25 000");
        }
        System.out.println("Оплачено картою: " + amount);
    }
}