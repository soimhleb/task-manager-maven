import java.lang.reflect.Field;

public class OrderValidator {
    public static boolean validate(Order order) throws IllegalAccessException {
        for (Field f : Order.class.getDeclaredFields()) {
            if (f.isAnnotationPresent(Validate.class)) {
                f.setAccessible(true);
                if (f.get(order) == null) return false;
            }
        }
        return order.getOrderType() != null;
    }
}
