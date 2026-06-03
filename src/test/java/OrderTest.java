import org.junit.jupiter.api.Test;
import task.model.Order;
import task.model.OrderStatus;
import task.model.OrderTypeEnum;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void testGettersSettersAndToString() {
        Order order = new Order(1L, "Test", OrderTypeEnum.ORDINARY);
        order.setId(2L);
        assertEquals(2L, order.getId());
        order.setDescription("New");
        assertEquals("New", order.getDescription());
        order.setOrderType(OrderTypeEnum.URGENT);
        assertEquals(OrderTypeEnum.URGENT, order.getOrderType());
        order.setStatus(OrderStatus.PROCESSED);
        assertEquals(OrderStatus.PROCESSED, order.getStatus());
        assertNotNull(order.toString());
    }

    @Test
    void testCreatedAt() {
        Order order = new Order(1L, "Test", OrderTypeEnum.ORDINARY);
        assertNotNull(order.getCreatedAt());
        LocalDateTime now = LocalDateTime.now();
        order.setCreatedAt(now);
        assertEquals(now, order.getCreatedAt());
    }

}