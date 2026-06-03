package task.consumer;

import task.validation.OrderValidator;
import task.model.Order;
import task.model.OrderStatus;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;

public class OrderConsumer implements Runnable {

    private final String name;
    private final BlockingQueue<Order> queue;
    private final ConcurrentHashMap<Long, Order> processed;

    public OrderConsumer(
            String name,
            BlockingQueue<Order> queue,
            ConcurrentHashMap<Long, Order> processed
    ) {
        this.name = name;
        this.queue = queue;
        this.processed = processed;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Order order = queue.take();

                if (order.getId() == -1L) {
                    System.out.println(name + " завершён");
                    break;
                }

                System.out.println(name + " взял заказ: " + order.getId());

                boolean isValid;

                try {
                    isValid = OrderValidator.validate(order);
                } catch (IllegalAccessException e) {
                    System.err.println(
                            "Ошибка доступа при валидации: "
                                    + e.getMessage()
                    );
                    isValid = false;
                }

                if (isValid) {
                    Thread.sleep(1000);

                    order.setStatus(OrderStatus.PROCESSED);

                    processed.put(order.getId(), order);

                    System.out.println(
                            name + " обработал заказ: " + order.getId()
                    );

                } else {

                    order.setStatus(OrderStatus.VALIDATION_FAILED);

                    processed.put(order.getId(), order);

                    System.err.println(
                            "Валидация не пройдена: " + order.getId()
                    );
                }
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}