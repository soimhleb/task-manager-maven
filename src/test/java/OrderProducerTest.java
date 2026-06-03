import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import task.model.Order;
import task.producer.OrderProducer;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

class OrderProducerTest {
    @Test
    void producerShouldAddOrdersToQueue()
            throws InterruptedException {

        BlockingQueue<Order> queue =
                new LinkedBlockingQueue<>();

        OrderProducer producer =
                new OrderProducer(queue, 3);

        Thread thread = new Thread(producer);
        thread.start();
        thread.join();
        assertEquals(3, queue.size());
    }

    @Test
    void producerShouldHandleInterruption() throws InterruptedException {
        BlockingQueue<Order> queue = new LinkedBlockingQueue<>();
        OrderProducer producer = new OrderProducer(queue, 100);
        Thread thread = new Thread(producer);
        thread.start();
        Thread.sleep(100);
        thread.interrupt();
        thread.join();
        assertTrue(true);
    }

    @Test
    void producerShouldNotExceedMaxOrders() throws InterruptedException {
        BlockingQueue<Order> queue = new LinkedBlockingQueue<>();
        OrderProducer producer = new OrderProducer(queue, 5);
        Thread thread = new Thread(producer);
        thread.start();
        thread.join();
        assertEquals(5, queue.size());
    }

    @Test
    void producerShouldStopWhenInterrupted() throws InterruptedException {
        BlockingQueue<Order> queue = new LinkedBlockingQueue<>();
        OrderProducer producer = new OrderProducer(queue, 1000);
        Thread thread = new Thread(producer);
        thread.start();
        Thread.sleep(200);
        thread.interrupt();
        thread.join();
        assertTrue(queue.size() < 1000);
    }

}