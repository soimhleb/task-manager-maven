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
                Order o = queue.take();

                if (o.getId() == -1L) {
                    System.out.println(name + " завершён");
                    break;
                }

                System.out.println(name + " взял заказ: " + o.getId());

                boolean ok;

                try {
                    ok = OrderValidator.validate(o);
                } catch (IllegalAccessException e) {
                    System.err.println(
                            "Ошибка доступа при валидации: "
                                    + e.getMessage()
                    );
                    ok = false;
                }

                if (ok) {
                    Thread.sleep(1000);

                    o.setStatus(OrderStatus.PROCESSED);

                    processed.put(o.getId(), o);

                    System.out.println(
                            name + " обработал заказ: " + o.getId()
                    );

                } else {

                    o.setStatus(OrderStatus.VALIDATION_FAILED);

                    processed.put(o.getId(), o);

                    System.err.println(
                            "Валидация не пройдена: " + o.getId()
                    );
                }
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}