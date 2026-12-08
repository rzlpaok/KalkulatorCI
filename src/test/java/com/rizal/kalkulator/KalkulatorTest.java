
package com.rizal.kalkulator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class KalkulatorTest {

    Kalkulator kalkulator = new Kalkulator();

    @Test
    public void testTambah() {
        assertEquals(15, kalkulator.tambah(10, 5));
    }

    @Test
    public void testKurang() {
        assertEquals(5, kalkulator.kurang(10, 5));
    }

    @Test
    public void testKali() {
        assertEquals(50, kalkulator.kali(10, 5));
    }

    @Test
    public void testBagi() {
        assertEquals(2.0, kalkulator.bagi(10, 5));
    }

    @Test
    public void testBagiDenganNol() {
        assertThrows(
            ArithmeticException.class,
            () -> kalkulator.bagi(10, 0)
        );
    }
}
