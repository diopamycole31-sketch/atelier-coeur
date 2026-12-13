package sn.isep.billetterie;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConversionTest {
    Conversion c = new Conversion();

    @Test
    void doitConvertirFcfaVersEuros() {
        assertEquals(1000.0, c.enEuros(655957), 0.01);
    }
    @Test
    void doitConvertirEurosVersFcfa() {
        assertEquals(655957.0, c.enFcfa(1000), 0.01);
    }
    @Test
    void doitRefuserMontantNegatifFcfa() {
        assertThrows(IllegalArgumentException.class, () -> c.enEuros(-5));
    }
    @Test
    void doitRefuserMontantNegatifEuros() {
        assertThrows(IllegalArgumentException.class, () -> c.enFcfa(-5));
    }
}