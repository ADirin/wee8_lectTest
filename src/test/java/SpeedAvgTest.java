import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SpeedAvgTest {

    @Test
    void testSpeedAvgNormal() {
        double result = SpeedAvg.speedAvg(10, 2);
        assertEquals(5.0, result);
    }

    @Test
    void testSpeedAvgDecimal() {
        double result = SpeedAvg.speedAvg(5, 2);
        assertEquals(2.5, result);
    }

    @Test
    void testSpeedAvgZeroTime() {
        assertThrows(IllegalArgumentException.class, () -> {
            SpeedAvg.speedAvg(10, 0);
        });
    }
}