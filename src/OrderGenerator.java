import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class OrderGenerator {
    private static final AtomicLong idGen = new AtomicLong(1);
    private static final Random rand = new Random();
    private static final String[] goods = {"Ноутбук","Телефон","Книга","Кресло"};
    private static final OrderTypeEnum[] types = OrderTypeEnum.values();
    public static Order generate() {
        return new Order(idGen.getAndIncrement(), goods[rand.nextInt(goods.length)], types[rand.nextInt(types.length)]);
    }
}