import org.junit.jupiter.api.Test;
import task.model.OrderStatus;
import task.model.OrderTypeEnum;
import static org.junit.jupiter.api.Assertions.*;

class EnumTest {

    @Test
    void enumsShouldHaveValues() {
        assertNotNull(OrderTypeEnum.values());
        assertNotNull(OrderStatus.values());
    }
}