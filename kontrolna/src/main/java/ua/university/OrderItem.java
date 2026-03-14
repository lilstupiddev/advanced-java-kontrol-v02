package ua.university;
import java.util.Objects;

public class OrderItem {

    private final String productId;
    private final int amountOf;
    private final double price;

    public OrderItem(String productId, int amountOf, double price) {
        this.productId = productId;
        this.amountOf = amountOf;
        this.price = price;
    }

    public double totalPrice() {
        return amountOf * price;
    }

    public String getProductId() {
        return productId;
    }

    public int getAmount() {
        return amountOf;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, amountOf, price);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj instanceof OrderItem == false) {
            return false;
        }
        OrderItem that = (OrderItem) obj;
        return amountOf == that.amountOf && Double.compare(that.price, price) == 0 && Objects.equals(productId, that.productId);
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "productId='" + productId + '\'' +
                ", кількість=" + amountOf +
                ", ціна=" + price +
                '}';
    }
}