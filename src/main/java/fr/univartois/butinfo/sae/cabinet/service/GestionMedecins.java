package fr.univartois.butinfo.sae.cabinet.service;
import fr.univartois.butinfo.sae.cabinet.enumeration.Specialite;
import fr.univartois.butinfo.sae.cabinet.modele.Medecin;
import java.util.ArrayList;
import java.util.List;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service de gestion des médecins du cabinet.
 */
public class GestionMedecins {
    private static final Logger LOGGER = LoggerFactory.getLogger(GestionMedecins.class.getPackageName());
    private final List<Medecin> medecins;

    /**
     * Constructeur : initialise la liste vide.
     */
    public GestionMedecins() {
        this.medecins = new ArrayList<>();
        // Charger les médecins depuis le stockage persistant si présent
        loadFromFile();
    }

    // -------------------------
    // CRUD
    // -------------------------

    /**
     * Enregistre un nouveau médecin (vérifie l'unicité du numéro d'ordre).
     */
    public void ajouterMedecin(Medecin medecin) {
        if (rechercherParNumeroOrdre(medecin.getNumeroOrdre()) != null) {
            LOGGER.error("ERREUR : Un médecin avec ce numéro d'ordre existe déjà.");
            return;
        }
        medecins.add(medecin);
        LOGGER.info("Médecin ajouté : Dr {}", medecin.getNomComplet());
        saveToFile();
    }

    /**
     * Recherche un médecin par son ID.
     */
    public Medecin rechercherParId(int id) {
        for (Medecin m : medecins) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    /**
     * Recherche un médecin par son numéro d'ordre.
     */
    public Medecin rechercherParNumeroOrdre(String numeroOrdre) {
        for (Medecin m : medecins) {
            if (m.getNumeroOrdre().equalsIgnoreCase(numeroOrdre)) return m;
        }
        return null;
    }

    /**
     * Recherche des médecins par nom ou prénom.
     */
    public List<Medecin> rechercherParNom(String terme) {
        List<Medecin> resultats = new ArrayList<>();
        String termeLower = terme.toLowerCase();
        for (Medecin m : medecins) {
            if (m.getNom().toLowerCase().contains(termeLower) ||
                m.getPrenom().toLowerCase().contains(termeLower)) {
                resultats.add(m);
            }
        }
        return resultats;
    }

    /**
     * Retourne tous les médecins d'une spécialité donnée.
     */
    public List<Medecin> rechercherParSpecialite(Specialite specialite) {
        List<Medecin> resultats = new ArrayList<>();
        for (Medecin m : medecins) {
            if (m.getSpecialite() == specialite) {
                resultats.add(m);
            }
        }
        return resultats;
    }

    /**
     * Met à jour les informations d'un médecin.
     */
    public void mettreAJourMedecin(int id, String nouveauNom, String nouveauPrenom, double nouveauTarifConsultation,
                                       String nouveauTel, String nouveauEmail,
                                       Specialite nouvelleSpecialite) {
        Medecin m = rechercherParId(id);
        if (m == null) {
            LOGGER.error("ERREUR : Médecin ID {} ",id," introuvable.");
            return;
        }
        m.setNom(nouveauNom);
        m.setPrenom(nouveauPrenom);
        m.setTarifHoraire(nouveauTarifConsultation);
        m.setTelephone(nouveauTel);
        m.setEmail(nouveauEmail);
        m.setSpecialite(nouvelleSpecialite);
        LOGGER.info("Médecin mis à jour : Dr {} ", m.getNomComplet());
        saveToFile();
    }

    /**
     * Supprime un médecin par son ID.
     */
    public boolean supprimerMedecin(int id) {
        Medecin m = rechercherParId(id);
        if (m == null) {
            LOGGER.info("ERREUR : Médecin ID= {}",id,"introuvable.");
            return false;
        }
        medecins.remove(m);
        LOGGER.info("Médecin supprimé : Dr {}",m.getNomComplet());
        saveToFile();
        return true;
    }

    // -------------------------
    // Persistance simple (serialization Java)
    // -------------------------
    private final Path storage = Path.of("data", "medecins.dat");

    private void saveToFile() {
        try {
            if (!Files.exists(storage.getParent())) {
                Files.createDirectories(storage.getParent());
            }
            try (ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(Files.newOutputStream(storage)))) {
                oos.writeObject(medecins);
            }
        } catch (IOException e) {
            LOGGER.error("Erreur sauvegarde médecins : {}", e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        try {
            if (!Files.exists(storage)) return;
            try (ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(Files.newInputStream(storage)))) {
                Object obj = ois.readObject();
                if (obj instanceof List) {
                    List<Medecin> loaded = (List<Medecin>) obj;
                    medecins.clear();
                    medecins.addAll(loaded);
                    // Mettre à jour le compteur d'ID pour éviter les collisions
                    int maxId = 0;
                    for (Medecin m : medecins) {
                        if (m.getId() > maxId) maxId = m.getId();
                    }
                    // Le compteur doit être au moins maxId+1
                    fr.univartois.butinfo.sae.cabinet.modele.Personne.setCompteurId(maxId + 1);
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            LOGGER.error("Erreur chargement médecins : {}", e.getMessage());
        }
    }

    /**
     * Retourne la liste complète des médecins.
     */
    public List<Medecin> listerTousLesMedecins() {
        return new ArrayList<>(medecins);
    }

    /**
     * Retourne le nombre total de médecins.
     */
    public int getNombreMedecins() {
        return medecins.size();
    }

}
