import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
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
}