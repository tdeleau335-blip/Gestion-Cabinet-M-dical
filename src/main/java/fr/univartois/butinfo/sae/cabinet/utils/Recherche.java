package fr.univartois.butinfo.sae.cabinet.utils;

import fr.univartois.butinfo.sae.cabinet.enumeration.Specialite;
import fr.univartois.butinfo.sae.cabinet.modele.Medecin;
import fr.univartois.butinfo.sae.cabinet.modele.Patient;
import fr.univartois.butinfo.sae.cabinet.service.GestionMedecins;
import fr.univartois.butinfo.sae.cabinet.service.GestionPatients;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Module de recherche transversale pour patients et médecins.
 * Regroupe les fonctionnalités de recherche avancée.
 */
public class Recherche {
    private static final Logger logger = LoggerFactory.getLogger(Recherche.class);
    private final GestionPatients gestionPatients;
    private final GestionMedecins gestionMedecins;

    /**
     * Constructeur : injecte les services nécessaires.
     */
    public Recherche(GestionPatients gestionPatients, GestionMedecins gestionMedecins) {
        this.gestionPatients = gestionPatients;
        this.gestionMedecins = gestionMedecins;
    }

    // -------------------------
    // Recherche patients
    // -------------------------

    /**
     * Recherche des patients par nom ou prénom.
     */
    public List<Patient> rechercherPatientParNom(String terme) {
        if (terme == null || terme.trim().isEmpty()) {
            logger.error("Le terme de recherche de patient fourni est invalide ou vide.");
        }
        List<Patient> resultats = gestionPatients.rechercherParNom(terme);
        if (resultats.isEmpty()) {
            logger.warn("Aucun patient trouvé pour le terme : \"{}\"", terme);
        }
        return resultats;
    }

    /**
     * Recherche un patient par son numéro de sécurité sociale.
     */
    public Patient rechercherPatientParSecu(String numeroSecu) {
        if (numeroSecu == null || numeroSecu.trim().isEmpty()) {
            logger.error("Le numéro de sécurité sociale fourni est invalide ou vide.");
        }
        Patient p = gestionPatients.rechercherParNumeroSecu(numeroSecu);
        if (p == null) {
            logger.warn("Aucun patient trouvé pour le numéro de sécu : {}", numeroSecu);
        }
        return p;
    }

    // -------------------------
    // Recherche médecins
    // -------------------------

    /**
     * Recherche des médecins par nom ou prénom.
     */
    public List<Medecin> rechercherMedecinParNom(String terme) {
        if (terme == null || terme.trim().isEmpty()) {
            logger.error("Le terme de recherche de médecin fourni est invalide ou vide.");
        }
        List<Medecin> resultats = gestionMedecins.rechercherParNom(terme);
        if (resultats.isEmpty()) {
            logger.warn("Aucun médecin trouvé pour le terme : \"{}\"", terme);
        }
        return resultats;
    }

    /**
     * Recherche des médecins par spécialité.
     */
    public List<Medecin> rechercherMedecinParSpecialite(Specialite specialite) {
        if (specialite == null) {
            logger.error("La spécialité fournie pour la recherche est nulle.");
        }
        List<Medecin> resultats = gestionMedecins.rechercherParSpecialite(specialite);
        if (resultats.isEmpty() && specialite != null) {
            logger.warn("Aucun médecin trouvé pour la spécialité : \"{}\"", specialite.getLibelle());
        }
        return resultats;
    }

    /**
     * Recherche un médecin par son numéro d'ordre.
     */
    public Medecin rechercherMedecinParOrdre(String numeroOrdre) {
        if (numeroOrdre == null || numeroOrdre.trim().isEmpty()) {
            logger.error("Le numéro d'ordre fourni est invalide ou vide.");
        }
        Medecin m = gestionMedecins.rechercherParNumeroOrdre(numeroOrdre);
        if (m == null) {
            logger.warn("Aucun médecin trouvé pour le n° d'ordre : {}", numeroOrdre);
        }
        return m;
    }

    @Override
    public String toString() {
        return "Module Recherche { patients=" + gestionPatients.getNombrePatients() +
               ", médecins=" + gestionMedecins.getNombreMedecins() + " }";
    }
}