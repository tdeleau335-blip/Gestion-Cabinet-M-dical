package fr.univartois.butinfo.sae.cabinet.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.sae.cabinet.enumeration.Specialite;
import fr.univartois.butinfo.sae.cabinet.modele.Medecin;
import fr.univartois.butinfo.sae.cabinet.modele.Medicament;
import fr.univartois.butinfo.sae.cabinet.modele.Ordonnance;
import fr.univartois.butinfo.sae.cabinet.modele.Patient;

public class GestionOrdonnancesTest {

	private GestionOrdonnances gestionOrdonnances;

    @BeforeEach
    void setUp() {
    	gestionOrdonnances = new GestionOrdonnances();
    }
    
    @AfterEach
    void detroySeUp() {
    	gestionOrdonnances = null;
    }
	
	@Test
	void creerOrdonnance_succes() {

	    Medecin medecin = new Medecin(
	            "Dupont", "Jean", "0600000000",
	            "doc@test.fr", "ORD001",
	            Specialite.GENERALISTE
	    );

	    Patient patient = new Patient(
	            "Martin", "Paul", "0700000000",
	            "paul@test.fr", "Lille",
	            LocalDate.of(2000, 1, 1),
	            "123456789",
	            20.0
	    );

	    Ordonnance ord = gestionOrdonnances.creerOrdonnance(
	            medecin,
	            patient,
	            LocalDate.now().plusDays(10),
	            "Remarques test"
	    );

	    assertNotNull(ord);
	    assertEquals(1, gestionOrdonnances.getNombreOrdonnances());
	}
	
	@Test
	void ajouterPrescription_succes() {
		Medecin medecin = new Medecin(
	            "Dupont", "Jean", "0600000000",
	            "doc@test.fr", "ORD001",
	            Specialite.GENERALISTE
	    );

	    Patient patient = new Patient(
	            "Martin", "Paul", "0700000000",
	            "paul@test.fr", "Lille",
	            LocalDate.of(2000, 1, 1),
	            "123456789",
	            20.0
	    );
	    Ordonnance ord = gestionOrdonnances.creerOrdonnance(
	            medecin,
	            patient,
	            LocalDate.now().plusDays(10),
	            "test"
	    );

	    Medicament medicament = new Medicament(
	            "Doliprane",
	            "Antidouleur",
	            2.5
	    );

	    gestionOrdonnances.ajouterPrescription(
	            ord.getId(),
	            medicament,
	            2,
	            "1 matin 1 soir",
	            5,
	            "Après repas"
	    );

	    assertEquals(1, ord.getPrescriptions().size());
	}
	
	@Test
	void ajouterPrescription_ordonnanceInexistante() {

	    Medicament medicament = new Medicament(
	            "Doliprane",
	            "Antidouleur",
	            2.5
	    );

	    gestionOrdonnances.ajouterPrescription(
	            999,
	            medicament,
	            2,
	            "1 matin 1 soir",
	            5,
	            "Après repas"
	    );

	    // rien ne doit crash
	    assertTrue(true);
	}
	
	@Test
	void rechercherParId_trouveOrdonnance() {

		Medecin medecin = new Medecin(
	            "Dupont", "Jean", "0600000000",
	            "doc@test.fr", "ORD001",
	            Specialite.GENERALISTE
	    );

	    Patient patient = new Patient(
	            "Martin", "Paul", "0700000000",
	            "paul@test.fr", "Lille",
	            LocalDate.of(2000, 1, 1),
	            "123456789",
	            20.0
	    );
		
	    Ordonnance ord = gestionOrdonnances.creerOrdonnance(
	            medecin,
	            patient,
	            LocalDate.now().plusDays(10),
	            "test"
	    );

	    Ordonnance resultat = gestionOrdonnances.rechercherParId(ord.getId());

	    assertNotNull(resultat);
	    assertEquals(ord.getId(), resultat.getId());
	}
	
	@Test
	void getOrdonnancesPatient_succes() {

		Medecin medecin = new Medecin(
	            "Dupont", "Jean", "0600000000",
	            "doc@test.fr", "ORD001",
	            Specialite.GENERALISTE
	    );

	    Patient patient = new Patient(
	            "Martin", "Paul", "0700000000",
	            "paul@test.fr", "Lille",
	            LocalDate.of(2000, 1, 1),
	            "123456789",
	            20.0
	    );
		
	    Ordonnance ord = gestionOrdonnances.creerOrdonnance(
	            medecin,
	            patient,
	            LocalDate.now().plusDays(10),
	            "test"
	    );

	    List<Ordonnance> resultat =
	            gestionOrdonnances.getOrdonnancesPatient(patient);

	    assertEquals(1, resultat.size());
	    assertTrue(resultat.contains(ord));
	}
	
	@Test
	void getOrdonnancesMedecin_succes() {

		Medecin medecin = new Medecin(
	            "Dupont", "Jean", "0600000000",
	            "doc@test.fr", "ORD001",
	            Specialite.GENERALISTE
	    );

	    Patient patient = new Patient(
	            "Martin", "Paul", "0700000000",
	            "paul@test.fr", "Lille",
	            LocalDate.of(2000, 1, 1),
	            "123456789",
	            20.0
	    );
	    
	    Ordonnance ord = gestionOrdonnances.creerOrdonnance(
	            medecin,
	            patient,
	            LocalDate.now().plusDays(10),
	            "test"
	    );

	    List<Ordonnance> resultat =
	            gestionOrdonnances.getOrdonnancesMedecin(medecin);

	    assertEquals(1, resultat.size());
	    assertTrue(resultat.contains(ord));
	}
	
	@Test
	void getOrdonnancesValides_succes() {

		Medecin medecin = new Medecin(
	            "Dupont", "Jean", "0600000000",
	            "doc@test.fr", "ORD001",
	            Specialite.GENERALISTE
	    );

	    Patient patient = new Patient(
	            "Martin", "Paul", "0700000000",
	            "paul@test.fr", "Lille",
	            LocalDate.of(2000, 1, 1),
	            "123456789",
	            20.0
	    );
	    Ordonnance ord = gestionOrdonnances.creerOrdonnance(
	            medecin,
	            patient,
	            LocalDate.now().plusDays(10),
	            "test"
	    );

	    List<Ordonnance> resultat = gestionOrdonnances.getOrdonnancesValides();

	    assertTrue(resultat.contains(ord));
	}
	
	@Test
	void listerToutesLesOrdonnances_succes() {

		Medecin medecin = new Medecin(
	            "Dupont", "Jean", "0600000000",
	            "doc@test.fr", "ORD001",
	            Specialite.GENERALISTE
	    );

	    Patient patient = new Patient(
	            "Martin", "Paul", "0700000000",
	            "paul@test.fr", "Lille",
	            LocalDate.of(2000, 1, 1),
	            "123456789",
	            20.0
	    );
	    gestionOrdonnances.creerOrdonnance(
	            medecin,
	            patient,
	            LocalDate.now().plusDays(10),
	            "test"
	    );

	    List<Ordonnance> resultat =
	            gestionOrdonnances.listerToutesLesOrdonnances();

	    assertEquals(1, resultat.size());
	}
	
	@Test
	void getNombreOrdonnances_compteCorrectement() {

		Medecin medecin = new Medecin(
	            "Dupont", "Jean", "0600000000",
	            "doc@test.fr", "ORD001",
	            Specialite.GENERALISTE
	    );

	    Patient patient = new Patient(
	            "Martin", "Paul", "0700000000",
	            "paul@test.fr", "Lille",
	            LocalDate.of(2000, 1, 1),
	            "123456789",
	            20.0
	    );
	    assertEquals(0, gestionOrdonnances.getNombreOrdonnances());

	    gestionOrdonnances.creerOrdonnance(
	            medecin,
	            patient,
	            LocalDate.now().plusDays(10),
	            "test"
	    );

	    assertEquals(1, gestionOrdonnances.getNombreOrdonnances());
	}
	
	
	
	
}
