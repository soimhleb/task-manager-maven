package task.validation;

import task.annotation.Validate;
import task.model.Order;

import java.lang.reflect.Field;

public class OrderValidator {
    public static boolean validate(Order order) throws IllegalAccessException {
        for (Field field : Order.class.getDeclaredFields()) {
            if (field.isAnnotationPresent(Validate.class)) {
                field.setAccessible(true);
                if (field.get(order) == null) return false;
            }
        }
        return order.getOrderType() != null;
    }
}
