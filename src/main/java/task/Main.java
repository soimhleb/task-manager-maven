package task;

import task.consumer.OrderConsumer;
import task.model.Order;
import task.model.OrderTypeEnum;
import task.producer.OrderProducer;

import java.util.concurrent.*;
import java.util.concurrent.ExecutionException;

public class Main {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        BlockingQueue<Order> queue = new LinkedBlockingQueue<>(5);
        ConcurrentHashMap<Long, Order> storage = new ConcurrentHashMap<>();
        OrderProducer producer = new OrderProducer(queue, 10);
        OrderConsumer firstConsumer =
                new OrderConsumer("Consumer-1", queue, storage);
        OrderConsumer secondConsumer =
                new OrderConsumer("Consumer-2", queue, storage);

        ExecutorService es = Executors.newFixedThreadPool(3);
        Future<?> producerFuture = es.submit(producer);

        es.submit(firstConsumer);
        es.submit(secondConsumer);

        producerFuture.get();

        queue.put(new Order(-1L, "STOP", OrderTypeEnum.ORDINARY));
        queue.put(new Order(-1L, "STOP", OrderTypeEnum.ORDINARY));

        es.shutdown();
        es.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("Обработано заказов: " + storage.size());

    }
}