package fr.univartois.butinfo.sae.cabinet.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.sae.cabinet.enumeration.Specialite;
import fr.univartois.butinfo.sae.cabinet.modele.Medecin;
import fr.univartois.butinfo.sae.cabinet.modele.Patient;

public class GestionPatientsTest {
	private GestionPatients gestionPatients;

    @BeforeEach
    void setUp() {
    	gestionPatients = new GestionPatients();
    }
    
    @AfterEach
    void detroySeUp() {
    	gestionPatients = null;
    }
	

        @Test
        void ajouterPatient_success() {
            Patient patient = new Patient(
                    "Dupont",
                    "Jean",
                    "0600000000",
                    "jean.dupont@test.fr",
                    "Paris",
                    LocalDate.of(2006, 5, 25),
                    "123456789",
                    20.0
            );


            gestionPatients.ajouterPatient(patient);

            Patient resultat = gestionPatients.rechercherParNumeroSecu("123456789");

            assertNotNull(resultat);
            assertEquals("Dupont", resultat.getNom());
            assertEquals("Jean", resultat.getPrenom());
    }
       
    @Test
    void ajouterPatient_doublon() {
            Patient patient = new Patient(
                    "Dupont",
                    "Jean",
                    "0600000000",
                    "jean.dupont@test.fr",
                    "Paris",
                    LocalDate.of(2006, 5, 25),
                    "123456789",
                    20.0
            );


            gestionPatients.ajouterPatient(patient);
            gestionPatients.ajouterPatient(patient);

            Patient resultat = gestionPatients.rechercherParNumeroSecu("123456789");

            assertNotNull(resultat);
            assertEquals("Dupont", resultat.getNom());
            assertEquals("Jean", resultat.getPrenom());
    }
    
    @Test
    void rechercherParNom_succes() {
    	Patient patient = new Patient(
                "Dupont",
                "Jean",
                "0600000000",
                "jean.dupont@test.fr",
                "Paris",
                LocalDate.of(2006, 5, 25),
                "123456789",
                20.0
        );
    	Patient patient2 = new Patient(
                "Martin",
                "Paul",
                "0600000000",
                "martin.paul@test.fr",
                "Paris",
                LocalDate.of(2006, 5, 25),
                "123456780",
                20.0
        );
    	
    	gestionPatients.ajouterPatient(patient);
    	gestionPatients.ajouterPatient(patient2);
    	
    	List<Patient> resultat =
                gestionPatients.rechercherParNom("Dupont");

        assertEquals(1, resultat.size());
        assertTrue(resultat.contains(patient));
    }
    
    @Test
    void mettreAJourPatient_succes() {

        Patient patient = new Patient(
                "Dupont",
                "Jean",
                "0600000000",
                "jean.dupont@test.fr",
                "Paris",
                LocalDate.of(2006, 5, 25),
                "123456789",
                20.0
        );

        gestionPatients.ajouterPatient(patient);

        gestionPatients.mettreAJourPatient(
                patient.getId(),
                "Martin",
                "Paul",
                "0700000000",
                "paul@test.fr",
                "Lille",
                50.0
        );

        Patient resultat = gestionPatients.rechercherParId(patient.getId());

        assertNotNull(resultat);
        assertEquals("Martin", resultat.getNom());
        assertEquals("Paul", resultat.getPrenom());
        assertEquals("0700000000", resultat.getTelephone());
        assertEquals("paul@test.fr", resultat.getEmail());
        assertEquals("Lille", resultat.getAdresse());
        assertEquals(50.0, resultat.getTauxRemboursement());
    }
    
    @Test
    void mettreAJourPatient_patientInexistant() {

        gestionPatients.mettreAJourPatient(
                -1,
                "Martin",
                "Paul",
                "0700000000",
                "paul@test.fr",
                "Lille",
                50.0
        );

        // on vérifie juste que rien ne crash
        assertEquals(gestionPatients.getNombrePatients(),0);
    }
    
    @Test
    void supprimerPatient_succes() {

        Patient patient = new Patient(
                "Dupont",
                "Jean",
                "0600000000",
                "jean.dupont@test.fr",
                "Paris",
                LocalDate.of(2006, 5, 25),
                "123456789",
                20.0
        );

        gestionPatients.ajouterPatient(patient);

        assertEquals(1, gestionPatients.getNombrePatients());

        gestionPatients.supprimerPatient(patient.getId());

        assertEquals(0, gestionPatients.getNombrePatients());
        assertNull(gestionPatients.rechercherParId(patient.getId()));
    }
    
    @Test
    void supprimerPatient_patientInexistant_neRienFaire() {

        Patient patient = new Patient(
                "Dupont",
                "Jean",
                "0600000000",
                "jean.dupont@test.fr",
                "Paris",
                LocalDate.of(2006, 5, 25),
                "123456789",
                20.0
        );

        gestionPatients.ajouterPatient(patient);

        gestionPatients.supprimerPatient(999);

        assertEquals(1, gestionPatients.getNombrePatients());
    }
    
    @Test
    void listerTousLesPatients_retourneTousLesPatients() {

        Patient p1 = new Patient(
                "Dupont", "Jean", "0600000000",
                "jean@test.fr", "Paris",
                LocalDate.of(2006, 5, 25),
                "123456789",
                20.0
        );

        Patient p2 = new Patient(
                "Martin", "Paul", "0700000000",
                "paul@test.fr", "Lille",
                LocalDate.of(2006, 5, 25),
                "123456780",
                20.0
        );

        gestionPatients.ajouterPatient(p1);
        gestionPatients.ajouterPatient(p2);

        List<Patient> resultat = gestionPatients.listerTousLesPatients();

        assertEquals(2, resultat.size());
        assertTrue(resultat.contains(p1));
        assertTrue(resultat.contains(p2));
    }
}
