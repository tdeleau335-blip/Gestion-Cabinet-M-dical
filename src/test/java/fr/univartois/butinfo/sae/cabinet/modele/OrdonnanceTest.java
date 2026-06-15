package fr.univartois.butinfo.sae.cabinet.modele;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static fr.univartois.butinfo.sae.cabinet.enumeration.Specialite.GENERALISTE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrdonnanceTest {
    @Test
    public void testConstructeurComplet() {
        //Given
        Medecin medecin= new Medecin("Dupon", "Jack","0123456789", "duponjack@gmail.com","6767", GENERALISTE, 45.67);
        Patient patient=new Patient("Burnz", "Jean", "0987654321", "jeanburnz@gmail.com", "1 rue de la chapelle", LocalDate.parse("2000-05-01"), "WXC67", 0.50);
        LocalDate dateValidite = LocalDate.parse("2023-05-01");
        String remarques="Mal de gorge";
        // WHen
        Ordonnance ordonnance = new Ordonnance(medecin,patient,dateValidite,remarques);
        // Then
        assertThat(ordonnance.getMedecin()).isEqualTo(medecin);
        assertThat(ordonnance.getPatient()).isEqualTo(patient);
        assertThat(ordonnance.getDateValidite()).isEqualTo(dateValidite);
        assertThat(ordonnance.getRemarques()).isEqualTo(remarques);
    }

    @Test
    void testConstructeurSimplifie() {
        //Given
        Medecin medecin= new Medecin("Dupon", "Jack","0123456789", "duponjack@gmail.com","6767", GENERALISTE, 45.67);
        Patient patient=new Patient("Burnz", "Jean", "0987654321", "jeanburnz@gmail.com", "1 rue de la chapelle", LocalDate.parse("2000-05-01"), "WXC67", 0.50);
        //When
        Ordonnance ordonnance = new Ordonnance(medecin, patient);
        //Then
        assertThat(ordonnance.getMedecin()).isEqualTo(medecin);
        assertThat(ordonnance.getPatient()).isEqualTo(patient);
       assertThat(ordonnance.getDateValidite()).isEqualTo(LocalDate.now().plusMonths(3));
       assertThat(ordonnance.getRemarques()).isEqualTo("");
    }

    @Test
    void testAjouterPrescription() {
        //Given
        Medecin medecin= new Medecin("Dupon", "Jack","0123456789", "duponjack@gmail.com","6767", GENERALISTE, 45.67);
        Patient patient=new Patient("Burnz", "Jean", "0987654321", "jeanburnz@gmail.com", "1 rue de la chapelle", LocalDate.parse("2000-05-01"), "WXC67", 0.50);
        LocalDate dateValidite = LocalDate.parse("2023-05-01");
        String remarques="Mal de gorge";
        Ordonnance ordonnance = new Ordonnance(medecin,patient,dateValidite,remarques);
        Medicament medoc =new Medicament("Paracetamol", "Le paracétamol (Doliprane, Dafalgan, Efferalgan…) est utilisé pour diminuer les douleurs d'intensité légère à modérée (antalgique) ou faire chuter la fièvre (antipyrétique)", 10.0);
        LignePrescription ligne=new LignePrescription(medoc, 3, "3 par jours MAX ",3, "Prendre en cas de douleur");
        // WHen
        ordonnance.ajouterPrescription(ligne);
        //Then
        assertThat(ordonnance.getPrescriptions()).hasSize(1);
        assertThat(ordonnance.getPrescriptions()).contains(ligne);

    }

    @Test
    void testSupprimerPrescription() {
        //Given
        Medecin medecin= new Medecin("Dupon", "Jack","0123456789", "duponjack@gmail.com","6767", GENERALISTE, 45.67);
        Patient patient=new Patient("Burnz", "Jean", "0987654321", "jeanburnz@gmail.com", "1 rue de la chapelle", LocalDate.parse("2000-05-01"), "WXC67", 0.50);
        LocalDate dateValidite = LocalDate.parse("2023-05-01");
        String remarques="Mal de gorge";
        Ordonnance ordonnance = new Ordonnance(medecin,patient,dateValidite,remarques);
        Medicament medoc =new Medicament("Paracetamol", "Le paracétamol (Doliprane, Dafalgan, Efferalgan…) est utilisé pour diminuer les douleurs d'intensité légère à modérée (antalgique) ou faire chuter la fièvre (antipyrétique)", 10.0);
        LignePrescription ligne=new LignePrescription(medoc, 3, "3 par jours MAX ",3, "Prendre en cas de douleur");
        ordonnance.ajouterPrescription(ligne);
        // WHen
        ordonnance.supprimerPrescription(medoc);
        //Then
        assertThat(ordonnance.getPrescriptions()).hasSize(0);
        assertThat(ordonnance.getPrescriptions()).isEmpty();

    }

    @Test
    void testEstValide() {
        //Given
        Medecin medecin= new Medecin("Dupon", "Jack","0123456789", "duponjack@gmail.com","6767", GENERALISTE, 45.67);
        Patient patient=new Patient("Burnz", "Jean", "0987654321", "jeanburnz@gmail.com", "1 rue de la chapelle", LocalDate.parse("2000-05-01"), "WXC67", 0.50);
        LocalDate dateValidite = LocalDate.parse("2023-05-01");
        String remarques="Mal de gorge";
        Ordonnance ordonnance = new Ordonnance(medecin,patient,dateValidite,remarques);
        //When
        ordonnance.estValide();
        //Then
        assertThat(ordonnance.estValide()).isFalse();
    }

    @Test
    void testPrixTotal() {
        //Given
        Medecin medecin= new Medecin("Dupon", "Jack","0123456789", "duponjack@gmail.com","6767", GENERALISTE, 45.67);
        Patient patient=new Patient("Burnz", "Jean", "0987654321", "jeanburnz@gmail.com", "1 rue de la chapelle", LocalDate.parse("2000-05-01"), "WXC67", 0.50);
        LocalDate dateValidite = LocalDate.parse("2023-05-01");
        String remarques="Mal de gorge";
        Ordonnance ordonnance = new Ordonnance(medecin,patient,dateValidite,remarques);
        Medicament dolipranne =new Medicament("Paracetamol", "Le paracétamol Doliprane est utilisé pour diminuer les douleurs d'intensité légère à modérée (antalgique) ou faire chuter la fièvre (antipyrétique)", 10.0);
        Medicament prozaczopixan =new Medicament("prozaczopixan", "Ce médicament est un antidépresseur de la famille des inhibiteurs de la recapture de la sérotonine.", 25.0);

        LignePrescription ligne1=new LignePrescription(dolipranne, 3, "3 par jours MAX ",3, "Prendre en cas de douleur");
        LignePrescription ligne2=new LignePrescription(prozaczopixan, 10, "2 par jours ",3, "Prendre matin et soir");
        ordonnance.ajouterPrescription(ligne1);
        ordonnance.ajouterPrescription(ligne2);
        //When
        double prixTotal=ordonnance.getPrixTotal();
        //Then
        assertEquals(17.50,prixTotal);
    }
}
