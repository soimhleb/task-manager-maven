import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import task.consumer.OrderConsumer;
import task.model.Order;
import task.model.OrderStatus;
import task.model.OrderTypeEnum;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

class OrderConsumerTest {
    @Test
    void consumerShouldProcessOrder()
            throws InterruptedException {

        BlockingQueue<Order> queue =
                new LinkedBlockingQueue<>();

        ConcurrentHashMap<Long, Order> storage =
                new ConcurrentHashMap<>();

        OrderConsumer consumer =
                new OrderConsumer(
                        "Consumer",
                        queue,
                        storage
                );

        Thread thread = new Thread(consumer);
        thread.start();

        Order order = new Order(
                1L,
                "Телефон",
                OrderTypeEnum.URGENT
        );

        queue.put(order);

        queue.put(new Order(
                -1L,
                "STOP",
                OrderTypeEnum.ORDINARY
        ));

        thread.join();
        assertNotNull(storage.get(1L));

        assertEquals(
                OrderStatus.PROCESSED,
                storage.get(1L).getStatus()
        );
    }

    @Test
    void consumerShouldHandleInvalidOrder() throws InterruptedException {
        BlockingQueue<Order> queue = new LinkedBlockingQueue<>();
        ConcurrentHashMap<Long, Order> storage = new ConcurrentHashMap<>();
        OrderConsumer consumer = new OrderConsumer("Consumer", queue, storage);
        Thread thread = new Thread(consumer);
        thread.start();

        Order invalidOrder = new Order(999L, "Невалидный", null);
        queue.put(invalidOrder);
        queue.put(new Order(-1L, "STOP", OrderTypeEnum.ORDINARY));

        thread.join();
        assertNotNull(storage.get(999L));
        assertEquals(OrderStatus.VALIDATION_FAILED, storage.get(999L).getStatus());
    }

    @Test
    void consumerShouldHandleInterruption() throws InterruptedException {
        BlockingQueue<Order> queue = new LinkedBlockingQueue<>();
        ConcurrentHashMap<Long, Order> storage = new ConcurrentHashMap<>();
        OrderConsumer consumer = new OrderConsumer("Consumer", queue, storage);
        Thread thread = new Thread(consumer);
        thread.start();
        Thread.sleep(100);
        thread.interrupt();
        thread.join();
        assertTrue(true);
    }

    @Test
    void consumerShouldProcessMultipleOrders() throws InterruptedException {
        BlockingQueue<Order> queue = new LinkedBlockingQueue<>();
        ConcurrentHashMap<Long, Order> storage = new ConcurrentHashMap<>();
        OrderConsumer consumer = new OrderConsumer("Consumer", queue, storage);
        Thread thread = new Thread(consumer);
        thread.start();

        for (int i = 1; i <= 5; i++) {
            queue.put(new Order((long) i, "Order" + i, OrderTypeEnum.ORDINARY));
        }
        queue.put(new Order(-1L, "STOP", OrderTypeEnum.ORDINARY));

        thread.join();
        assertEquals(5, storage.size());
        for (int i = 1; i <= 5; i++) {
            assertEquals(OrderStatus.PROCESSED, storage.get((long) i).getStatus());
        }
    }

}