import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import task.generator.OrderGenerator;
import task.model.Order;

class OrderGeneratorTest {
    @Test
    void shouldGenerateOrder() {
        Order order = OrderGenerator.generate();

        assertNotNull(order);
        assertNotNull(order.getId());
        assertNotNull(order.getDescription());
        assertNotNull(order.getOrderType());
        assertNotNull(order.getStatus());
    }
}