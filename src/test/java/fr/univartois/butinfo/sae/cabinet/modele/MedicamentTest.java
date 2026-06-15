package fr.univartois.butinfo.sae.cabinet.modele;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class MedicamentTest {
    @Test
    void testConstructeur() {
        Medicament medoc = new Medicament("Paracetamol", "Antalgique", 10.0);
        assertThat(medoc.getNom()).isEqualTo("Paracetamol");
        assertThat(medoc.getDescription()).isEqualTo("Antalgique");
        assertThat(medoc.getPrix()).isEqualTo(10.0);
    }

    @Test
    void testSetNom() {
        Medicament medoc = new Medicament("Paracetamol", "Antalgique", 10.0);
        medoc.setNom("Doliprane");
        assertThat(medoc.getNom()).isEqualTo("Doliprane");
    }

    @Test
    void testSetDescription() {
        Medicament medoc = new Medicament("Paracetamol", "Antalgique", 10.0);
        medoc.setDescription("Antipyrétique");
        assertThat(medoc.getDescription()).isEqualTo("Antipyrétique");
    }

    @Test
    void testSetPrix() {
        Medicament medoc = new Medicament("Paracetamol", "Antalgique", 10.0);
        medoc.setPrix(15.0);
        assertThat(medoc.getPrix()).isEqualTo(15.0);
    }
}
