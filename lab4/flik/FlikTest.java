package flik;

import org.junit.Test;
import static flik.Flik.isSameNumber;
import static org.junit.Assert.*;

public class FlikTest {

    @Test
    public void testLittle() {
        assertTrue(isSameNumber(10, 10));
    }

    @Test
    public void testLarge() {
        assertTrue(isSameNumber(500, 500));
    }
}
