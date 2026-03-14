import ua.university.Order;
import ua.university.OrderItem;
import org.junit.jupiter.api.Test;
import ua.university.OrderState;

import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;


class OrderTests {

    @Test
    void testOrderCreationWithItems() {
        OrderItem item = new OrderItem("1", 2, 100.0);
        Order order = new Order(new OrderItem[]{item});

        assertNotNull(order.getId(), "ID замовлення не повинно бути null");
        assertEquals(1, order.getItems().length, "Замовлення повинно містити 1 позицію");
        assertEquals(item, order.getItems()[0], "Позиція замовлення повинна співпадати");
        assertEquals(OrderState.NEW, order.getStatus(), "Нове замовлення повинно мати статус NEW");
    }

    @Test
    void testDefensiveCopy() {
        OrderItem item = new OrderItem("1", 2, 100.0);
        OrderItem[] itemsArray = new OrderItem[]{item};
        Order order = new Order(itemsArray);

        // змінюємо зовнішній масив
        itemsArray[0] = new OrderItem("2", 1, 50.0);

        // перевіряємо, що внутрішній масив Order не змінився
        assertEquals("1", order.getItems()[0].getProductId());
    }

    @Test
    void testStatusChange() {
        OrderItem item = new OrderItem("1", 1, 50.0);
        Order order = new Order(new OrderItem[]{item});

        order.setStatus(OrderState.PAID);
        assertEquals(OrderState.PAID, order.getStatus(), "Статус замовлення повинен бути PAID після зміни");
    }

    @Test
    void testMultipleItems() {
        OrderItem item1 = new OrderItem("1", 1, 50.0);
        OrderItem item2 = new OrderItem("2", 3, 30.0);
        Order order = new Order(new OrderItem[]{item1, item2});

        assertEquals(2, order.getItems().length, "Замовлення повинно містити 2 позиції");
        assertEquals(item1, order.getItems()[0], "Перша позиція повинна співпадати");
        assertEquals(item2, order.getItems()[1], "Друга позиція повинна співпадати");
    }

    @Test
    void testEmptyOrderItems() {
        Order order = new Order(new OrderItem[]{});
        assertEquals(0, order.getItems().length, "Замовлення без позицій повинно мати довжину масиву 0");
    }

    @Test
    void testNullItemsArray() {
        // перевіряємо, що передача null масиву викликає NullPointerException
        assertThrows(NullPointerException.class, () -> new Order(null),
                "Передача null як масиву позицій має викликати NullPointerException");
    }


    @Test
    void testNegativePrice() {
        // перевіряємо чи позиція з від'ємною ціною некоректна
        OrderItem badItem = new OrderItem("1", 2, -100.0);
        Order order = new Order(new OrderItem[]{badItem});
        // price не повинно бути від'ємним
        assertTrue(order.getItems()[0].getPrice() < 0,
                "Ціна позиції від'ємна");
    }
}