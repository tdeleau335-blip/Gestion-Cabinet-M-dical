package fr.univartois.butinfo.sae.cabinet.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.sae.cabinet.enumeration.Specialite;
import fr.univartois.butinfo.sae.cabinet.modele.Medecin;

public class GestionMedecinsTest {
	private GestionMedecins gestionMedecins;

    @BeforeEach
    void setUp() {
        gestionMedecins = new GestionMedecins();
    }
    
    @AfterEach
    void detroySeUp() {
    	gestionMedecins = null;
    }

    @Test
    void ajouterMedecin_AvecNumeroOrdreUnique() {
        Medecin medecin = new Medecin(
                "Dupont",
                "Jean",
                "0600000000",
                "jean.dupont@test.fr",
                "ORD123",
                Specialite.GENERALISTE
        );

        gestionMedecins.ajouterMedecin(medecin);

        Medecin resultat = gestionMedecins.rechercherParNumeroOrdre("ORD123");

        assertNotNull(resultat);
        assertEquals("ORD123", resultat.getNumeroOrdre());
        assertEquals("Dupont", resultat.getNom());
    }

    @Test
    void ajouterMedecin_DoublonNumeroOrdre() {
        Medecin medecin1 = new Medecin(
                "Dupont",
                "Jean",
                "0600000000",
                "jean.dupont@test.fr",
                "ORD123",
                Specialite.GENERALISTE
        );

        Medecin medecin2 = new Medecin(
                "Martin",
                "Paul",
                "0700000000",
                "paul.martin@test.fr",
                "ORD123",
                Specialite.CARDIOLOGUE
        );
        gestionMedecins.ajouterMedecin(medecin1);
        gestionMedecins.ajouterMedecin(medecin2);

        Medecin resultat = gestionMedecins.rechercherParNumeroOrdre("ORD123");

        assertNotNull(resultat);
        assertEquals("Dupont", resultat.getNom());
        assertEquals("Jean", resultat.getPrenom());
    }
    
    @Test
    void rechercherParSpecialite_RetourneLesMedecinsCorrespondants() {
        Medecin generaliste = new Medecin(
                "Dupont", "Jean", "0600000000",
                "jean@test.fr", "ORD001",
                Specialite.GENERALISTE
        );

        Medecin cardiologue = new Medecin(
                "Martin", "Paul", "0700000000",
                "paul@test.fr", "ORD002",
                Specialite.CARDIOLOGUE
        );

        gestionMedecins.ajouterMedecin(generaliste);
        gestionMedecins.ajouterMedecin(cardiologue);

        List<Medecin> resultat =
                gestionMedecins.rechercherParSpecialite(Specialite.GENERALISTE);

        assertEquals(1, resultat.size());
        assertTrue(resultat.contains(generaliste));
    }
    
    @Test
    public void rechercherParId_falseid() {
    	String numeroOrdre = "ORD123";
         Medecin resultat = gestionMedecins.rechercherParNumeroOrdre(numeroOrdre);
         assertNull(resultat);
    }

    @Test
    void rechercherParNom_TrouveParNom() {
        Medecin medecin = new Medecin(
                "Dupont", "Jean", "0600000000",
                "jean@test.fr", "ORD001",
                Specialite.GENERALISTE);

        gestionMedecins.ajouterMedecin(medecin);

        List<Medecin> resultat = gestionMedecins.rechercherParNom("Dup");

        assertEquals(1, resultat.size());
        assertTrue(resultat.contains(medecin));
    }
    
    @Test
    void rechercherParNom_TrouveParPrenom() {
        Medecin medecin = new Medecin(
                "Dupont", "Jean", "0600000000",
                "jean@test.fr", "ORD001",
                Specialite.GENERALISTE);

        gestionMedecins.ajouterMedecin(medecin);

        List<Medecin> resultat = gestionMedecins.rechercherParNom("Jean");

        assertEquals(1, resultat.size());
        assertTrue(resultat.contains(medecin));
    }
    
    @Test
    void rechercherParSpecialite_RetourneListeVideSiAucunResultat() {
        Medecin cardiologue = new Medecin(
                "Martin", "Paul", "0700000000",
                "paul@test.fr", "ORD002",
                Specialite.CARDIOLOGUE
        );

        gestionMedecins.ajouterMedecin(cardiologue);

        List<Medecin> resultat =
                gestionMedecins.rechercherParSpecialite(Specialite.GENERALISTE);

        assertTrue(resultat.isEmpty());
    }
    
    @Test
    public void rechercherParId_trueId() {
    	String numeroOrdre = "ORD123";
    	 Medecin medecin = new Medecin(
                 "Dupont",
                 "Jean",
                 "0600000000",
                 "jean.dupont@test.fr",
                 "ORD123",
                 Specialite.GENERALISTE
         );

         gestionMedecins.ajouterMedecin(medecin);
         Medecin resultat = gestionMedecins.rechercherParNumeroOrdre(numeroOrdre);
         assertEquals("Dupont", resultat.getNom());
    }
    
    @Test
    void mettreAJourMedecin_ModifieLesInformationsDuMedecin() {
        Medecin medecin = new Medecin(
                "Dupont",
                "Jean",
                "0600000000",
                "jean@test.fr",
                "ORD001",
                Specialite.GENERALISTE,
                30.0
        );

        gestionMedecins.ajouterMedecin(medecin);

        gestionMedecins.mettreAJourMedecin(
                medecin.getId(),
                "Martin",
                "Paul",
                50.0,
                "0700000000",
                "paul@test.fr",
                Specialite.CARDIOLOGUE
        );

        Medecin resultat = gestionMedecins.rechercherParId(medecin.getId());

        assertNotNull(resultat);
        assertEquals("Martin", resultat.getNom());
        assertEquals("Paul", resultat.getPrenom());
        assertEquals(50.0, resultat.getTarifHoraire());
        assertEquals("0700000000", resultat.getTelephone());
        assertEquals("paul@test.fr", resultat.getEmail());
        assertEquals(Specialite.CARDIOLOGUE, resultat.getSpecialite());
    }
    
    @Test
    void mettreAJourMedecin_IdInexistant_NeFaitRien() {
        assertDoesNotThrow(() ->
                gestionMedecins.mettreAJourMedecin(
                        -1,
                        "Martin",
                        "Paul",
                        50.0,
                        "0700000000",
                        "paul@test.fr",
                        Specialite.CARDIOLOGUE
                )
        );
    }
    @Test
    void supprimerMedicin_IdExistant() {
    	Medecin medecin = new Medecin(
                "Dupont",
                "Jean",
                "0600000000",
                "jean@test.fr",
                "ORD001",
                Specialite.GENERALISTE,
                30.0
        );

        gestionMedecins.ajouterMedecin(medecin);
        gestionMedecins.supprimerMedecin(medecin.getId());
        
        Medecin resultat = gestionMedecins.rechercherParId(medecin.getId());

        assertNull(resultat);
    }
    
    @Test
    void supprimerMedicin_IdNonExistant() {
        boolean result = gestionMedecins.supprimerMedecin(-1);
        assertEquals(result,false);
    }

    @Test
    void listerTousLesMedecins_RetourneTousLesMedecins() {
        Medecin medecin1 = new Medecin(
                "Dupont", "Jean", "0600000000",
                "jean@test.fr", "ORD001",
                Specialite.GENERALISTE);

        Medecin medecin2 = new Medecin(
                "Martin", "Paul", "0700000000",
                "paul@test.fr", "ORD002",
                Specialite.CARDIOLOGUE);

        gestionMedecins.ajouterMedecin(medecin1);
        gestionMedecins.ajouterMedecin(medecin2);

        List<Medecin> resultat = gestionMedecins.listerTousLesMedecins();

        assertEquals(2, resultat.size());
        assertTrue(resultat.contains(medecin1));
        assertTrue(resultat.contains(medecin2));
    }
    
    @Test
    void listerTousLesMedecins_RetourneUneCopie() {
        Medecin medecin = new Medecin(
                "Dupont", "Jean", "0600000000",
                "jean@test.fr", "ORD001",
                Specialite.GENERALISTE);

        gestionMedecins.ajouterMedecin(medecin);

        List<Medecin> resultat = gestionMedecins.listerTousLesMedecins();
        resultat.clear();

        assertEquals(1, gestionMedecins.getNombreMedecins());
    }
    
    @Test
    void getNombreMedecins_RetourneLeNombreCorrect() {
        assertEquals(0, gestionMedecins.getNombreMedecins());

        gestionMedecins.ajouterMedecin(
                new Medecin(
                        "Dupont", "Jean", "0600000000",
                        "jean@test.fr", "ORD001",
                        Specialite.GENERALISTE));

        assertEquals(1, gestionMedecins.getNombreMedecins());

        gestionMedecins.ajouterMedecin(
                new Medecin(
                        "Martin", "Paul", "0700000000",
                        "paul@test.fr", "ORD002",
                        Specialite.CARDIOLOGUE));

        assertEquals(2, gestionMedecins.getNombreMedecins());
    }
}
