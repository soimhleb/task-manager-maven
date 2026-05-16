import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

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