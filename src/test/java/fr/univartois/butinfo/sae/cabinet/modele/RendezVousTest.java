package fr.univartois.butinfo.sae.cabinet.modele;

<<<<<<< HEAD
import org.junit.jupiter.api.Test;

=======
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.sae.cabinet.enumeration.Specialite;
import fr.univartois.butinfo.sae.cabinet.enumeration.StatutRendezVous;

>>>>>>> ce84bc8 (Tests unitaires – RendezVous)
public class RendezVousTest {

	private Patient patient;
	private Medecin medecin;
	
	LocalDateTime dateHeure = LocalDateTime.of(2026, 6, 15, 10, 0);

	@BeforeEach
	void setUp() {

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
	void constructeur_simplifie_definit_duree_par_defaut() {

	    RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            LocalDateTime.of(2026, 6, 15, 10, 0),
	            "Consultation"
	    );

	    assertEquals(30, rdv.getDureeMinutes());
	}
	
	@Test
	void confirmer_changeToConfime() {
		RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            LocalDateTime.of(2026, 6, 15, 10, 0),
	            "test"
	    );
		rdv.confirmer();
		assertEquals(StatutRendezVous.CONFIRME, rdv.getStatut());
		
	}
	
	@Test
<<<<<<< HEAD
	public void annulerTest () {
		// Arrange

		// Act

		// Assert

		}
	@Test
	public void terminerTest () {
		// Arrange

		// Act

		// Assert

		}
	@Test
	public void prixConstultationTest () {
		// Arrange
		// Act

		// Assert

		}
	@Test
	public void HashCodeTest () {
		// Arrange

		// Act

		// Assert

		}
	@Test
	public void equalsTest () {
		// Arrange

		// Act

		// Assert

		}
	@Test
	public void toStringTest () {
		// Arrange

		// Act

		// Assert

		}
=======
	void confirmer_neChangePasSiNonPlanifie() {

	    RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            LocalDateTime.of(2026, 6, 15, 10, 0),
	            "test"
	    );

	    rdv.terminer(); // passe à TERMINE
	    rdv.confirmer(); // ne doit rien changer

	    assertEquals(StatutRendezVous.TERMINE, rdv.getStatut());
	}
	
	@Test
	void annuler_changeStatut_enAnnule() {

	    RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            LocalDateTime.of(2026, 6, 15, 10, 0),
	            "test"
	    );

	    rdv.annuler();

	    assertEquals(StatutRendezVous.ANNULE, rdv.getStatut());
	}
	
	@Test
	void annuler_neChangePasSiTermine() {

	    RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            LocalDateTime.of(2026, 6, 15, 10, 0),
	            "test"
	    );

	    rdv.terminer();
	    rdv.annuler();

	    assertEquals(StatutRendezVous.TERMINE, rdv.getStatut());
	}
	
	@Test
	void terminer_changeStatut_enTermine() {

	    RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            LocalDateTime.of(2026, 6, 15, 10, 0),
	            "test"
	    );

	    rdv.terminer();

	    assertEquals(StatutRendezVous.TERMINE, rdv.getStatut());
	}
	
	@Test
	void getId_retourneId() {

	    RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            LocalDateTime.of(2026, 6, 15, 10, 0),
	            "test"
	    );

	    assertTrue(rdv.getId() > 0); // ou assertNotNull si id objet
	}
	
	@Test
	void getPatient_retourneBonPatient() {

	    RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            LocalDateTime.of(2026, 6, 15, 10, 0),
	            "test"
	    );

	    assertEquals(patient, rdv.getPatient());
	}
	
	@Test
	void getMedecin_retourneBonMedecin() {

	    RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            LocalDateTime.of(2026, 6, 15, 10, 0),
	            "test"
	    );

	    assertEquals(medecin, rdv.getMedecin());
	}
	
	@Test
	void getDateHeure_retourneBonneDate() {

	    LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	    RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            date,
	            "test"
	    );

	    assertEquals(date, rdv.getDateHeure());
	}
	
	
	@Test
	void prixConsultation_calculCorrect() {

	    RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            LocalDateTime.of(2026, 6, 15, 10, 0),
	            "test"
	    );

	    rdv.setDureeMinutes(60);

	    double prix = rdv.prixConsultation();

	    assertEquals(
	            medecin.getTarifHoraire() * patient.getTauxRemboursement(),
	            prix
	    );
	}
	
	@Test
	void setDateHeure_modifDateHeure() {

	    RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            LocalDateTime.of(2026, 6, 15, 10, 0),
	            "test"
	    );

	    rdv.setDateHeure(dateHeure);

	    assertEquals(dateHeure, rdv.getDateHeure());
	}
	
	@Test
	void prixConsultation_30Minutes() {

	    RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            LocalDateTime.of(2026, 6, 15, 10, 0),
	            "test"
	    );

	    rdv.setDureeMinutes(30);

	    double prix = rdv.prixConsultation();

	    assertEquals(
	            medecin.getTarifHoraire() * 0 * patient.getTauxRemboursement(),
	            prix
	    );
	}
	
	@Test
	void setStatut_modifieLeStatut() {

	    RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            LocalDateTime.of(2026, 6, 15, 10, 0),
	            "test"
	    );

	    rdv.setStatut(StatutRendezVous.CONFIRME);

	    assertEquals(StatutRendezVous.CONFIRME, rdv.getStatut());
	}
	
	@Test
	void setMotif_modifeleMotif() {

	    RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            LocalDateTime.of(2026, 6, 15, 10, 0),
	            "test"
	    );

	    rdv.setMotif("*");

	    assertEquals("*", rdv.getMotif());
	}
	
	@Test
	void getMotif_retourneLeMotif() {

	    RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            LocalDateTime.of(2026, 6, 15, 10, 0),
	            "Consultation douleur"
	    );

	    assertEquals("Consultation douleur", rdv.getMotif());
	}
	
	
	
	
	
	@Test
	void prixConsultation_correctAvecDecimal() {

	    RendezVous rdv = new RendezVous(
	            patient,
	            medecin,
	            LocalDateTime.of(2026, 6, 15, 10, 0),
	            "test"
	    );

	    rdv.setDureeMinutes(30);

	    double prix = rdv.prixConsultation();

	    assertEquals(
	            medecin.getTarifHoraire() * 0.5 * patient.getTauxRemboursement(),
	            prix
	    );
	}
	

	  
	  @Test
	  void equals_dateDifferente_retourneFalse() {

	      RendezVous r1 = new RendezVous(
	              patient, medecin,
	              LocalDateTime.of(2026, 6, 15, 10, 0),
	              "test"
	      );

	      RendezVous r2 = new RendezVous(
	              patient, medecin,
	              LocalDateTime.of(2026, 6, 15, 11, 0),
	              "test"
	      );

	      assertNotEquals(r1, r2);
	  }
	
	  @Test
	  void equals_patientDifferent_retourneFalse() {

	      Patient autrePatient = new Patient(
	              "Durand",
	              "Paul",
	              "0700000000",
	              "paul@test.fr",
	              "Lille",
	              LocalDate.of(2000, 1, 1),
	              "987654321",
	              20.0
	      );

	      LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	      RendezVous r1 = new RendezVous(patient, medecin, date, "test");
	      RendezVous r2 = new RendezVous(autrePatient, medecin, date, "test");

	      assertNotEquals(r1, r2);
	  }
	  
	  @Test
	  void equals_medecinDifferent_retourneFalse() {

	      Medecin autreMedecin = new Medecin(
	              "Martin",
	              "Jean",
	              "0600000000",
	              "martin@test.fr",
	              "ORD002",
	              Specialite.GENERALISTE
	      );

	      LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	      RendezVous r1 = new RendezVous(patient, medecin, date, "test");
	      RendezVous r2 = new RendezVous(patient, autreMedecin, date, "test");

	      assertNotEquals(r1, r2);
	  }
	  
	  @Test
	  void hashCode_consistentAvecEquals() {

	      LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	      RendezVous r1 = new RendezVous(patient, medecin, date, "test");
	      RendezVous r2 = new RendezVous(patient, medecin, date, "test");

	      assertEquals(r1.hashCode(), r2.hashCode());
	  }
	  
	  @Test
	  void toString_contientInformationsImportantes() {

	      LocalDateTime date = LocalDateTime.of(2026, 6, 15, 10, 0);

	      RendezVous rdv = new RendezVous(patient, medecin, date, "test");

	      String str = rdv.toString();

	      assertTrue(str.contains("RDV"));
	      assertTrue(str.contains(patient.getNomComplet()));
	      assertTrue(str.contains(medecin.getNomComplet()));
	      assertTrue(str.contains("Motif"));
	  }
	  
>>>>>>> ce84bc8 (Tests unitaires – RendezVous)
}
