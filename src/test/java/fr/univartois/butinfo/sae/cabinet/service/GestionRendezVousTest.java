package fr.univartois.butinfo.sae.cabinet.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.sae.cabinet.enumeration.Specialite;
import fr.univartois.butinfo.sae.cabinet.enumeration.StatutRendezVous;
import fr.univartois.butinfo.sae.cabinet.modele.Medecin;
import fr.univartois.butinfo.sae.cabinet.modele.Patient;
import fr.univartois.butinfo.sae.cabinet.modele.RendezVous;

public class GestionRendezVousTest {
	private GestionRendezVous gestion;

	private Patient patient;
	private Medecin medecin;

	@BeforeEach
	void setUp() {
	    gestion = new GestionRendezVous();

	    medecin = new Medecin(
	            "Dupont", "Jean", "0600000000",
	            "doc@test.fr", "ORD001",
	            Specialite.GENERALISTE
	    );

	    patient = new Patient(
	            "Martin", "Paul", "0700000000",
	            "paul@test.fr", "Lille",
	            LocalDate.of(2000, 1, 1),
	            "123456789",
	            20.0
	    );
	}
	
	@Test
	void prendreRendezVous_succes() {

	    LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	    RendezVous rdv = gestion.prendreRendezVous(
	            patient,
	            medecin,
	            date,
	            30,
	            "Consultation"
	    );

	    assertNotNull(rdv);
	    assertEquals(1, gestion.getNombreRendezVous());
	}
	
	@Test
	void prendreRendezVous_medecinIndisponible_retourneNull() {

	    LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	    gestion.prendreRendezVous(patient, medecin, date, 30, "1er RDV");

	    RendezVous rdv2 = gestion.prendreRendezVous(patient, medecin, date, 30, "doublon");

	    assertNull(rdv2);
	    assertEquals(1, gestion.getNombreRendezVous());
	}
	
	@Test
	void annulerRendezVous_inexistant_neRienFait() {

	    gestion.annulerRendezVous(999);

	    assertEquals(0, gestion.getNombreRendezVous());
	}
	
	@Test
	void annulerRendezVous_succes() {

	    LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	    RendezVous rdv = gestion.prendreRendezVous(
	            patient, medecin, date, 30, "test");

	    gestion.annulerRendezVous(rdv.getId());

	    assertEquals(StatutRendezVous.ANNULE, rdv.getStatut());
	}
	
	@Test
	void confirmerRendezVous_succes() {

	    LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	    RendezVous rdv = gestion.prendreRendezVous(
	            patient, medecin, date, 30, "test");

	    gestion.confirmerRendezVous(rdv.getId());

	    assertEquals(StatutRendezVous.CONFIRME, rdv.getStatut());
	}
	
	@Test
	void confirmerRendezVous_falled() {

	    LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	    RendezVous rdv = gestion.prendreRendezVous(
	            patient, medecin, date, 30, "test");

	    gestion.confirmerRendezVous(-1);

	    assertNotEquals(StatutRendezVous.CONFIRME, rdv.getStatut());
	}
	
	
	@Test
	void terminerRendezVous_succes() {

	    LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	    RendezVous rdv = gestion.prendreRendezVous(
	            patient, medecin, date, 30, "test");

	    boolean result = gestion.terminerRendezVous(rdv.getId());

	    assertTrue(result);
	    assertEquals(StatutRendezVous.TERMINE, rdv.getStatut());
	}
	
	@Test
	void terminerRendezVous_falled() {

	    LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	    RendezVous rdv = gestion.prendreRendezVous(
	            patient, medecin, date, 30, "test");

	    boolean result = gestion.terminerRendezVous(-1);

	    assertTrue(!result);
	}
	
	
	@Test
	void rechercherParId_trouveRdv() {

	    LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	    RendezVous rdv = gestion.prendreRendezVous(
	            patient, medecin, date, 30, "test");

	    RendezVous resultat = gestion.rechercherParId(rdv.getId());

	    assertNotNull(resultat);
	}
	
	@Test
	void getRendezVousPatient_succes() {

	    LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	    RendezVous rdv = gestion.prendreRendezVous(
	            patient, medecin, date, 30, "test");

	    List<RendezVous> resultat = gestion.getRendezVousPatient(patient);

	    assertEquals(1, resultat.size());
	    assertTrue(resultat.contains(rdv));
	}
	
	@Test
	void getRendezVousMedecin_succes() {

	    LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	    RendezVous rdv = gestion.prendreRendezVous(
	            patient, medecin, date, 30, "test");

	    List<RendezVous> resultat = gestion.getRendezVousMedecin(medecin);

	    assertEquals(1, resultat.size());
	}
	
	@Test
	void getRendezVousParStatut_succes() {

	    LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	    RendezVous rdv = gestion.prendreRendezVous(
	            patient, medecin, date, 30, "test");

	    gestion.confirmerRendezVous(rdv.getId());

	    List<RendezVous> resultat =
	            gestion.getRendezVousParStatut(StatutRendezVous.CONFIRME);

	    assertEquals(1, resultat.size());
	}
	
	@Test
	void estDisponible_medecinDisponible() {

	    LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	    assertTrue(gestion.estDisponible(medecin, date));
	}
	
	@Test
	void estDisponible_medecinIndisponible() {

	    LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	    gestion.prendreRendezVous(patient, medecin, date, 30, "test");

	    assertFalse(gestion.estDisponible(medecin, date));
	}
	
	@Test
	void listerTousLesRendezVous_succes() {

	    LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	    gestion.prendreRendezVous(patient, medecin, date, 30, "test");

	    List<RendezVous> resultat = gestion.listerTousLesRendezVous();

	    assertEquals(1, resultat.size());
	}
	
	
}
