package sn.isep.billetterie;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CalculTarifTest {

    private final CalculTarif calcul = new CalculTarif();

    @Test
    void un_adulte_en_zone_1_paie_200_francs() {
        // Arrange : le calculateur est prêt (champ ci-dessus)
        // Act
        int prix = calcul.prix(1, 30, false);
        // Assert
        assertThat(prix).isEqualTo(200);
    }
    @Test
void un_adulte_en_zone_3_paie_600_francs() {
    // Act
    int prix = calcul.prix(3, 30, false);
    // Assert
    assertThat(prix).isEqualTo(600);
}
 // <-- fin de ton test zone 3, ligne 25



@Test
void senior_70_ans_zone_2_paie_200() {
    int prix = calcul.prix(2, 70, false);
    assertThat(prix).isEqualTo(200);
}

@Test
void etudiant_60_ans_zone_2_paie_200_une_seule_reduction() {
    int prix = calcul.prix(2, 60, true);
    assertThat(prix).isEqualTo(200);
}

@Test
void etudiant_20_ans_zone_2_paie_300_reclamation() {
    int prix = calcul.prix(2, 20, true);
    assertThat(prix).isEqualTo(300);
}

    // TODO chapitre 2 : un test par ligne du tableau des tarifs.
    // TODO chapitre 3 : paramétrer les limites (4 et 5 ans, 59 et 60 ans) et les refus.
           @Test
    void senior_70_ans_zone_3_paie_300() {
        assertThat(calcul.prix(3, 70, false)).isEqualTo(300);
    }

    @Test
    void enfant_5_ans_zone_1_paie_200() {
        assertThat(calcul.prix(1, 5, false)).isEqualTo(200);
    }
}
