import org.junit.jupiter.api.Test;
import task.model.OrderStatus;
import task.model.OrderTypeEnum;
import static org.junit.jupiter.api.Assertions.*;

class EnumCoverageTest {
    @Test
    void testEnumValues() {
        assertNotNull(OrderStatus.CREATED);
        assertNotNull(OrderStatus.PROCESSED);
        assertNotNull(OrderStatus.VALIDATION_FAILED);
        assertNotNull(OrderTypeEnum.ORDINARY);
        assertNotNull(OrderTypeEnum.URGENT);
    }
}