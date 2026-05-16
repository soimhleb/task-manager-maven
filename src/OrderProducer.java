import java.util.concurrent.BlockingQueue;

public class OrderProducer implements Runnable {
    private final BlockingQueue<Order> queue;
    private final int maxOrders;
    public OrderProducer(BlockingQueue<Order> queue, int maxOrders) { this.queue = queue; this.maxOrders = maxOrders; }
    @Override
    public void run() {
        int produced = 0;
        try {
            while (produced < maxOrders) {
                Order o = OrderGenerator.generate();

                System.out.println(
                        "Producer создал заказ: " + o.getId()
                );

                queue.put(o);
                produced++;
                Thread.sleep(500);
            }
        } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        System.out.println("Producer завершён");
    }
}