package fr.univartois.butinfo.sae.cabinet.modele;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
public class LignePrescriptionTest {
    @Test
    void testConstructeurComplet() {
        Medicament medoc = new Medicament("Paracetamol", "Antalgique", 10.0);
        LignePrescription ligne = new LignePrescription(medoc, 3, "3 par jour", 7, "Prendre après repas");
        assertThat(ligne.getMedicament()).isEqualTo(medoc);
        assertThat(ligne.getQuantite()).isEqualTo(3);
        assertThat(ligne.getPosologie()).isEqualTo("3 par jour");
        assertThat(ligne.getDureeTraitement()).isEqualTo(7);
        assertThat(ligne.getInstructions()).isEqualTo("Prendre après repas");
    }

    @Test
    void testConstructeurSimplifie() {
        Medicament medoc = new Medicament("Paracetamol", "Antalgique", 10.0);
        LignePrescription ligne = new LignePrescription(medoc, "1 par jour", 5);
        assertThat(ligne.getQuantite()).isEqualTo(1);
        assertThat(ligne.getInstructions()).isEqualTo("Aucune instruction particulière");
    }

    @Test
    void testSetPosologie() {
        Medicament medoc = new Medicament("Paracetamol", "Antalgique", 10.0);
        LignePrescription ligne = new LignePrescription(medoc, "1 par jour", 5);
        ligne.setPosologie("2 par jour");
        assertThat(ligne.getPosologie()).isEqualTo("2 par jour");
    }

    @Test
    void testSetQuantite() {
        Medicament medoc = new Medicament("Paracetamol", "Antalgique", 10.0);
        LignePrescription ligne = new LignePrescription(medoc, "1 par jour", 5);
        ligne.setQuantite(4);
        assertThat(ligne.getQuantite()).isEqualTo(4);
    }

    @Test
    void testSetDureeTraitement() {
        Medicament medoc = new Medicament("Paracetamol", "Antalgique", 10.0);
        LignePrescription ligne = new LignePrescription(medoc, "1 par jour", 5);
        ligne.setDureeTraitement(10);
        assertThat(ligne.getDureeTraitement()).isEqualTo(10);
    }

    @Test
    void testSetInstructions() {
        Medicament medoc = new Medicament("Paracetamol", "Antalgique", 10.0);
        LignePrescription ligne = new LignePrescription(medoc, "1 par jour", 5);
        ligne.setInstructions("Prendre à jeun");
        assertThat(ligne.getInstructions()).isEqualTo("Prendre à jeun");
    }

}
