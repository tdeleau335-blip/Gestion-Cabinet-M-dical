package fr.univartois.butinfo.sae.cabinet.service;

import fr.univartois.butinfo.sae.cabinet.modele.Medicament;
import java.util.ArrayList;
import java.util.List;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service de gestion des médicaments disponibles dans le système.
 */
public class GestionMedicaments {
    private static final Logger LOGGER = LoggerFactory.getLogger(GestionMedicaments.class.getPackageName());
    private final List<Medicament> medicaments;

    /**
     * Constructeur : initialise la liste vide.
     */
    public GestionMedicaments() {
        this.medicaments = new ArrayList<>();
        // Charger les médicaments depuis le stockage persistant si présent
        loadFromFile();
    }

    // -------------------------
    // CRUD
    // -------------------------

    /**
     * Ajoute un médicament s'il n'existe pas déjà (même nom + principe actif).
     */
    public void ajouterMedicament(Medicament medicament) {
        if (medicaments.contains(medicament)) {
            LOGGER.error("ERREUR : Ce médicament existe déjà.");
            return;
        }
        medicaments.add(medicament);
        LOGGER.info("Médicament ajouté : {} ",medicament.getNom());
        saveToFile();
    }

    /**
     * Recherche un médicament par son ID.
     */
    public Medicament rechercherParId(int id) {
        for (Medicament m : medicaments) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    /**
     * Recherche des médicaments dont le nom contient le terme donné.
     */
    public List<Medicament> rechercherParNom(String terme) {
        List<Medicament> resultats = new ArrayList<>();
        String termeLower = terme.toLowerCase();
        for (Medicament m : medicaments) {
            if (m.getNom().toLowerCase().contains(termeLower)) {
                resultats.add(m);
            }
        }
        return resultats;
    }


    /**
     * Supprime un médicament par son ID.
     */
    public boolean supprimerMedicament(int id) {
        Medicament m = rechercherParId(id);
        if (m == null) {
            LOGGER.error("ERREUR : Médicament ID={} introuvable.", id);
            return false;
        }
        medicaments.remove(m);
        LOGGER.info("Médicament supprimé : {} ", m.getNom());
        saveToFile();
        return true;
    }

    /**
     * Retourne la liste complète des médicaments.
     */
    public List<Medicament> listerTousLesMedicaments() {
        return new ArrayList<>(medicaments);
    }

    /**
     * Retourne le nombre total de médicaments.
     */
    public int getNombreMedicaments() {
        return medicaments.size();
    }

    // -------------------------
    // Persistance simple (serialization Java)
    // -------------------------
    private final Path storage = Path.of("data", "medicaments.dat");

    private void saveToFile() {
        try {
            if (!Files.exists(storage.getParent())) {
                Files.createDirectories(storage.getParent());
            }
            try (ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(Files.newOutputStream(storage)))) {
                oos.writeObject(medicaments);
            }
        } catch (IOException e) {
            LOGGER.error("Erreur sauvegarde médicaments : {}", e.getMessage());
        }
    }


    private void loadFromFile() {

    }

}
