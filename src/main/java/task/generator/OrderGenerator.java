package task.generator;

import task.model.Order;
import task.model.OrderTypeEnum;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class OrderGenerator {
    private static final AtomicLong idGenerator = new AtomicLong(1);
    private static final Random random = new Random();
    private static final String[] productNames = {"Ноутбук","Телефон","Книга","Кресло"};
    private static final OrderTypeEnum[] types = OrderTypeEnum.values();
    public static Order generate() {
        return new Order(idGenerator.getAndIncrement(), productNames[random.nextInt(productNames.length)], types[random.nextInt(types.length)]);
    }
}