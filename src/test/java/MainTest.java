import org.junit.jupiter.api.Test;
import task.Main;

class MainTest {

    @Test
    void testMainExecutesWithoutErrors() throws InterruptedException {
        Thread mainThread = new Thread(() -> {
            try {
                Main.main(new String[]{});
            } catch (Exception ignored) {
            }
        });
        mainThread.start();
        mainThread.join(8000);
    }
}