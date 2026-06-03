import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import task.model.Order;
import task.model.OrderTypeEnum;
import task.validation.OrderValidator;

class OrderValidatorTest {
    @Test
    void shouldValidateCorrectOrder() throws IllegalAccessException {
        Order order = new Order(
                1L,
                "Ноутбук",
                OrderTypeEnum.ORDINARY
        );

        boolean result = OrderValidator.validate(order);

        assertTrue(result);
    }
    @Test
    void shouldFailValidationWhenIdIsNull()
            throws IllegalAccessException {

        Order order = new Order(
                null,
                "Ноутбук",
                OrderTypeEnum.ORDINARY
        );

        boolean result = OrderValidator.validate(order);

        assertFalse(result);
    }
    @Test
    void shouldFailValidationWhenTypeIsNull()
            throws IllegalAccessException {

        Order order = new Order(
                1L,
                "Ноутбук",
                null
        );

        boolean result = OrderValidator.validate(order);

        assertFalse(result);
    }
}