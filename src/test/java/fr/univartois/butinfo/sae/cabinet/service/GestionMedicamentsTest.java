package fr.univartois.butinfo.sae.cabinet.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.sae.cabinet.modele.Medicament;

public class GestionMedicamentsTest {
	private GestionMedicaments gestionMedicaments;

    @BeforeEach
    void setUp() {
    	gestionMedicaments = new GestionMedicaments();
    }
    
    @AfterEach
    void detroySeUp() {
    	gestionMedicaments = null;
    }
    
    @Test
    void ajouterMedicament_success() {

        Medicament medicament = new Medicament(
                "Doliprane",
                "Antidouleur",
                2.5
        );

        gestionMedicaments.ajouterMedicament(medicament);

        assertEquals(1, gestionMedicaments.getNombreMedicaments());
    }
    
    @Test
    void ajouterMedicament_doublon_neAjoutePas() {

        Medicament medicament = new Medicament(
                "Doliprane",
                "Antidouleur",
                2.5
        );

        gestionMedicaments.ajouterMedicament(medicament);
        gestionMedicaments.ajouterMedicament(medicament); // même objet

        assertEquals(1, gestionMedicaments.getNombreMedicaments());
    }
    
    @Test
    void rechercherParId_trouveMedicament() {

        Medicament medicament = new Medicament(
                "Doliprane",
                "Antidouleur",
                2.5
        );

        gestionMedicaments.ajouterMedicament(medicament);

        Medicament resultat = gestionMedicaments.rechercherParId(medicament.getId());

        assertNotNull(resultat);
        assertEquals("Doliprane", resultat.getNom());
    }
    
    @Test
    void rechercherParId_inexistant_retourneNull() {

        Medicament resultat = gestionMedicaments.rechercherParId(999);

        assertNull(resultat);
    }
    
    @Test
    void rechercherParNom_succes() {

        Medicament m1 = new Medicament("Doliprane", "Antidouleur", 2.5);
        Medicament m2 = new Medicament("Dolizone", "Test", 3.0);

        gestionMedicaments.ajouterMedicament(m1);
        gestionMedicaments.ajouterMedicament(m2);

        List<Medicament> resultat =
                gestionMedicaments.rechercherParNom("Doli");

        assertEquals(2, resultat.size());
        assertTrue(resultat.contains(m1));
        assertTrue(resultat.contains(m2));
    }
    
    @Test
    void rechercherParNom_aucunResultat() {

        Medicament m1 = new Medicament("Doliprane", "Antidouleur", 2.5);

        gestionMedicaments.ajouterMedicament(m1);

        List<Medicament> resultat =
                gestionMedicaments.rechercherParNom("XYZ");

        assertTrue(resultat.isEmpty());
    }
    
    @Test
    void supprimerMedicament_succes() {

        Medicament m = new Medicament("Doliprane", "Antidouleur", 2.5);

        gestionMedicaments.ajouterMedicament(m);

        boolean resultat = gestionMedicaments.supprimerMedicament(m.getId());

        assertTrue(resultat);
        assertEquals(0, gestionMedicaments.getNombreMedicaments());
    }
    
    @Test
    void supprimerMedicament_inexistant_retourneFalse() {

        boolean resultat = gestionMedicaments.supprimerMedicament(999);

        assertFalse(resultat);
    }
    
    @Test
    void listerTousLesMedicaments_retourneTous() {

        Medicament m1 = new Medicament("Doliprane", "Antidouleur", 2.5);
        Medicament m2 = new Medicament("Aspirine", "Anti-inflammatoire", 3.0);

        gestionMedicaments.ajouterMedicament(m1);
        gestionMedicaments.ajouterMedicament(m2);

        List<Medicament> resultat = gestionMedicaments.listerTousLesMedicaments();

        assertEquals(2, resultat.size());
        assertTrue(resultat.contains(m1));
        assertTrue(resultat.contains(m2));
    }
    
    @Test
    void getNombreMedicaments_compteCorrectement() {

        assertEquals(0, gestionMedicaments.getNombreMedicaments());

        gestionMedicaments.ajouterMedicament(
                new Medicament("Doliprane", "Antidouleur", 2.5));

        assertEquals(1, gestionMedicaments.getNombreMedicaments());
    }
    
}
