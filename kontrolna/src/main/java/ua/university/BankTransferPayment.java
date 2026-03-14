package ua.university;

public class BankTransferPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {

        double total = amount * 1.015;

        System.out.println("Банківський переказ (з урахуванням 1.5% комісії): " + total);
    }
}