package sn.isep.billetterie;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class CalculTarifTest {
    CalculTarif tarif = new CalculTarif();

    @Test
    void zone1Coute200() { assertEquals(200, tarif.prix(1, 30, false)); }
    @Test
    void zone2Coute400() { assertEquals(400, tarif.prix(2, 30, false)); }
    @Test
    void zone3Coute600() { assertEquals(600, tarif.prix(3, 30, false)); }
    @Test
    void moinsDe5AnsGratuit() {
        assertEquals(0, tarif.prix(1, 4, false));
        assertEquals(0, tarif.prix(1, 0, false));
    }
    @Test
    void a5AnsPaye() { assertEquals(200, tarif.prix(1, 5, false)); }
    @Test
    void senior60A50Pourcent() { assertEquals(100, tarif.prix(1, 60, false)); }
    @Test
    void a59AnsPasSenior() { assertEquals(200, tarif.prix(1, 59, false)); }
    @Test
    void etudiantA25Pourcent() { assertEquals(150, tarif.prix(1, 30, true)); }
    @Test
    void seniorEtudiantGarde50Pourcent() { assertEquals(100, tarif.prix(1, 65, true)); }

    @ParameterizedTest
    @ValueSource(ints = {0, 4, -1})
    void zonesInconnuesRefusees(int zone) {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> tarif.prix(zone, 30, false));
        assertEquals("Zone inconnue : " + zone, e.getMessage());
    }

    @Test
    void ageNegatifRefuseAvecMessageExact() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> tarif.prix(1, -1, false));
        assertEquals("Age negatif : -1", e.getMessage());
    }
}