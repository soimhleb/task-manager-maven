import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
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
}