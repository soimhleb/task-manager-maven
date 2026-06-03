package task.producer;

import task.generator.OrderGenerator;
import task.model.Order;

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
                Order order = OrderGenerator.generate();

                System.out.println(
                        "Producer создал заказ: " + order.getId()
                );

                queue.put(order);
                produced++;
                Thread.sleep(500);
            }
        } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        System.out.println("Producer завершён");
    }
}