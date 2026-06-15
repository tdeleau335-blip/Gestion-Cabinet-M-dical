package fr.univartois.butinfo.sae.cabinet.modele;
import fr.univartois.butinfo.sae.cabinet.enumeration.Specialite;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static fr.univartois.butinfo.sae.cabinet.enumeration.Specialite.GENERALISTE;
import static fr.univartois.butinfo.sae.cabinet.enumeration.Specialite.CARDIOLOGUE;

public class PatientTest {

    @Test
    void testConstructeurComplet() {
        Medecin medecin = new Medecin("Dupont", "Jack", "0123456789", "jack@gmail.com", "6767", GENERALISTE, 45.67);
        assertThat(medecin.getNumeroOrdre()).isEqualTo("6767");
        assertThat(medecin.getSpecialite()).isEqualTo(GENERALISTE);
        assertThat(medecin.getTarifHoraire()).isEqualTo(45.67);
    }

    @Test
    void testConstructeurSimplifie() {
        Medecin medecin = new Medecin("Dupont", "Jack", "0123456789", "jack@gmail.com", "6767", GENERALISTE);
        assertThat(medecin.getTarifHoraire()).isEqualTo(30.00);
    }

    @Test
    void testSetSpecialite() {
        Medecin medecin = new Medecin("Dupont", "Jack", "0123456789", "jack@gmail.com", "6767", GENERALISTE);
        medecin.setSpecialite(CARDIOLOGUE);
        assertThat(medecin.getSpecialite()).isEqualTo(CARDIOLOGUE);
    }

    @Test
    void testSetTarifHoraire() {
        Medecin medecin = new Medecin("Dupont", "Jack", "0123456789", "jack@gmail.com", "6767", GENERALISTE);
        medecin.setTarifHoraire(60.00);
        assertThat(medecin.getTarifHoraire()).isEqualTo(60.00);
    }
}


