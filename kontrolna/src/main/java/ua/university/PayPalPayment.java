package ua.university;
import ua.university.PaymentException;

public class PayPalPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {

        if (amount < 200) {
            throw new PaymentException("PayPal приймає суму від 200");
        }
        System.out.println("Оплачено за допомогою PayPal: " + amount);
    }
}