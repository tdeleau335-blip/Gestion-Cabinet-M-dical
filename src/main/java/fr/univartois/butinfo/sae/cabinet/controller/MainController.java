package fr.univartois.butinfo.sae.cabinet.controller;

import fr.univartois.butinfo.sae.cabinet.modele.Medecin;
import fr.univartois.butinfo.sae.cabinet.modele.Medicament;
import fr.univartois.butinfo.sae.cabinet.modele.Ordonnance;
import fr.univartois.butinfo.sae.cabinet.modele.Patient;
import fr.univartois.butinfo.sae.cabinet.modele.RendezVous;
import fr.univartois.butinfo.sae.cabinet.service.GestionMedecins;
import fr.univartois.butinfo.sae.cabinet.service.GestionMedicaments;
import fr.univartois.butinfo.sae.cabinet.service.GestionOrdonnances;
import fr.univartois.butinfo.sae.cabinet.service.GestionPatients;
import fr.univartois.butinfo.sae.cabinet.service.GestionRendezVous;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {
    @FXML
    private Button buttonAddMedecin;

    @FXML
    private Button buttonAddMedicament;

    @FXML
    private Button buttonAddOrdonnance;

    @FXML
    private Button buttonAddPatient;

    @FXML
    private Button buttonAddRendezVous;

    @FXML
    private Button buttonAnnulerRendezVous;

    @FXML
    private Button buttonDeleteMedecin;

    @FXML
    private Button buttonDeleteMedicament;

    @FXML
    private Button buttonDeleteOrdonnance;

    @FXML
    private Button buttonDeletePatient;

    @FXML
    private DatePicker datePickerRdv;

    @FXML
    private TextArea detailMedecin;

    @FXML
    private TextArea detailMedicament;

    @FXML
    private TextArea detailOrdonnance;

    @FXML
    private TextArea detailPatient;

    @FXML
    private TextArea detailRendezVous;

    @FXML
    private ListView<?> listeMedecins;

    @FXML
    private ListView<?> listeMedicaments;

    @FXML
    private ListView<?> listeOrdonnances;

    @FXML
    private ListView<?> listePatients;

    @FXML
    private ListView<?> listeRendezVous;

    // Service et modèle pour la vue
    private final GestionMedecins gestionMedecins = new GestionMedecins();
    private final ObservableList<Medecin> medecinsObservable = FXCollections.observableArrayList();
    private final GestionMedicaments gestionMedicaments = new GestionMedicaments();
    private final ObservableList<Medicament> medicamentsObservable = FXCollections.observableArrayList();
    private final GestionPatients gestionPatients = new GestionPatients();
    private final ObservableList<Patient> patientsObservable = FXCollections.observableArrayList();
    private final GestionRendezVous gestionRendezVous = new GestionRendezVous();
    private final ObservableList<RendezVous>  rendezVousObservable = FXCollections.observableArrayList();
    private final GestionOrdonnances gestionOrdonnances = new GestionOrdonnances();
    private final ObservableList<Ordonnance> ordonnancesObservable = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // ===== MÉDECINS =====
        // Associer la liste observable au ListView et afficher le nom complet
        @SuppressWarnings("unchecked")
        ListView<Medecin> lv = (ListView<Medecin>) listeMedecins;
        lv.setItems(medecinsObservable);
        lv.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(Medecin item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getNomComplet());
            }
        });

        // Remplir la liste observable depuis le service (persistance chargée au démarrage)
        medecinsObservable.addAll(gestionMedecins.listerTousLesMedecins());

        // Lorsqu'on sélectionne un médecin, afficher ses détails
        lv.getSelectionModel().selectedItemProperty().addListener((obs, oldV, newV) -> {
            if (newV == null) {
                detailMedecin.clear();
            } else {
                detailMedecin.setText(newV.toString());
            }
        });

        // ===== MÉDICAMENTS =====

        ListView<Medicament> lvMed = (ListView<Medicament>) listeMedicaments;
        lvMed.setItems(medicamentsObservable);
        lvMed.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(Medicament item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getNom());
            }
        });

        // Remplir la liste observable depuis le service (persistance chargée au démarrage)
        medicamentsObservable.addAll(gestionMedicaments.listerTousLesMedicaments());

        // Lorsqu'on sélectionne un médicament, afficher ses détails
        lvMed.getSelectionModel().selectedItemProperty().addListener((obs, oldV, newV) -> {
            if (newV == null) {
                detailMedicament.clear();
            } else {
                detailMedicament.setText(newV.toString());
            }
        });
        
        // ===== Patient =====

        ListView<Patient> lvPat = (ListView<Patient>) listePatients;
        lvPat.setItems(patientsObservable);
        lvPat.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(Patient item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getNom());
            }
        });

        // Remplir la liste observable depuis le service (persistance chargée au démarrage)
        patientsObservable.addAll(gestionPatients.listerTousLesPatients());

        // Lorsqu'on sélectionne un médicament, afficher ses détails
        lvPat.getSelectionModel().selectedItemProperty().addListener((obs, oldV, newV) -> {
            if (newV == null) {
                detailPatient.clear();
            } else {
                detailPatient.setText(newV.toString());
            }
        });

        // ====RDV====
        ListView<RendezVous> lvRdv = (ListView<RendezVous>) listeRendezVous;
        lvRdv.setItems(rendezVousObservable);
        lvRdv.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(RendezVous item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.toString());
            }
        });

        rendezVousObservable.addAll(gestionRendezVous.listerTousLesRendezVous());

        lvRdv.getSelectionModel().selectedItemProperty().addListener((obs, oldV, newV) -> {
            if (newV == null) {
                detailRendezVous.clear();
            } else {
                detailRendezVous.setText(newV.toString());
            }
        });
        
        // ==== Ordonnance ====
        ListView<Ordonnance> lvOrd = (ListView<Ordonnance>) listeOrdonnances;
        lvOrd.setItems(ordonnancesObservable);
        lvOrd.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(Ordonnance item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.toString());
            }
        });

        ordonnancesObservable.addAll(gestionOrdonnances.listerToutesLesOrdonnances());

        lvOrd.getSelectionModel().selectedItemProperty().addListener((obs, oldV, newV) -> {
            if (newV == null) {
                detailOrdonnance.clear();
            } else {
            	detailOrdonnance.setText(newV.toString());
            }
        });
    }

    @FXML
    void ajouterMedecin(ActionEvent event) throws IOException {
        // Ouvrir la fenêtre FXML dédiée au formulaire de médecin
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr.univartois.butinfo.sae.cabinet.view/view-medecin-form.fxml"));

            Parent root = loader.load();
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Ajouter un médecin");
            Scene scene = new Scene(root);
            


            
            stage.setScene(scene);
            stage.showAndWait();
            // Récupérer le résultat depuis le contrôleur
            fr.univartois.butinfo.sae.cabinet.controller.MedecinFormController ctrl = loader.getController();
            Medecin m = ctrl.getResult();
            if (m != null) {
                gestionMedecins.ajouterMedecin(m);
                medecinsObservable.add(m);
            }

    }

    @FXML
    void ajouterMedicament(ActionEvent event) throws IOException {
        // Ouvrir la fenêtre FXML dédiée au formulaire de médecin
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr.univartois.butinfo.sae.cabinet.view/view-medicament-form.fxml"));

        Parent root = loader.load();
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Ajouter un medicament");
        Scene scene = new Scene(root);


        var cssResource = getClass().getResource("/fr.univartois.butinfo.sae.cabinet.css/style.css");
        if (cssResource != null) {
            scene.getStylesheets().add(cssResource.toExternalForm());
        }

        stage.setScene(scene);
        stage.showAndWait();
        // Récupérer le résultat depuis le contrôleur
        fr.univartois.butinfo.sae.cabinet.controller.MedicamentFormController ctrl = loader.getController();
        Medicament med = ctrl.getResult();
        if (med != null) {
            gestionMedicaments.ajouterMedicament(med);
            medicamentsObservable.add(med);
        }

    }


    @FXML
    void ajouterOrdonnance(ActionEvent event) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fr.univartois.butinfo.sae.cabinet.view/view-ordonnance-form.fxml")
        );

        Parent root = loader.load();

        OrdonnanceController ctrl = loader.getController();

        ctrl.setPatients(patientsObservable);
        ctrl.setMedecins(medecinsObservable);
        ctrl.setMedicaments(medicamentsObservable);

        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Ajouter une ordonnance");

        Scene scene = new Scene(root);

        var cssResource = getClass().getResource("/fr.univartois.butinfo.sae.cabinet.css/style.css");
        if (cssResource != null) {
            scene.getStylesheets().add(cssResource.toExternalForm());
        }

        stage.setScene(scene);

        stage.showAndWait();

        Ordonnance ord = ctrl.getResult();

        if (ord != null) {
            gestionOrdonnances.creerOrdonnance(
                    ord.getMedecin(),
                    ord.getPatient(),
                    ord.getDateValidite(),
                    ord.getRemarques()
            );

            ordonnancesObservable.add(ord);
        }
    }

    @FXML
    void ajouterPatient(ActionEvent event) throws IOException {
    	 // Ouvrir la fenêtre FXML dédiée au formulaire de médecin
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr.univartois.butinfo.sae.cabinet.view/view-patient-form.fxml"));

        Parent root = loader.load();
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Ajouter un medicament");
        Scene scene = new Scene(root);


        

        stage.setScene(scene);
        stage.showAndWait();
        // Récupérer le résultat depuis le contrôleur
        fr.univartois.butinfo.sae.cabinet.controller.PatientFormControler ctrl = loader.getController();
        Patient pat = ctrl.getResult();
        if (pat != null) {
            gestionPatients.ajouterPatient(pat);
            patientsObservable.add(pat);
        }
    }

    @FXML
    void ajouterRendezVous(ActionEvent event) throws IOException {
        // Ouvrir la fenêtre FXML dédiée au formulaire de RDV
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr.univartois.butinfo.sae.cabinet.view/view-rdv-form.fxml"));

        Parent root = loader.load();
        
        // Passer les listes de médecins et patients au contrôleur
        RdvFormController ctrl = loader.getController();
        ctrl.setMedecins(gestionMedecins.listerTousLesMedecins());
        ctrl.setPatients(gestionPatients.listerTousLesPatients());
        
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Ajouter un rendez-vous");
        Scene scene = new Scene(root);

        var cssResource = getClass().getResource("/fr.univartois.butinfo.sae.cabinet.css/style.css");
        if (cssResource != null) scene.getStylesheets().add(cssResource.toExternalForm());

        stage.setScene(scene);
        stage.showAndWait();
        
        // Récupérer le résultat depuis le contrôleur
        RendezVous rdv = ctrl.getResult();
        if (rdv != null) {
            gestionRendezVous.prendreRendezVous(rdv);
            rendezVousObservable.add(rdv);
        }
    }

    @FXML
    void annulerRendezVous(ActionEvent event) {
        ListView<RendezVous> lv = (ListView<RendezVous>) listeRendezVous;
        RendezVous rdv = lv.getSelectionModel().getSelectedItem();
        if (rdv != null ){
            rendezVousObservable.remove(rdv);
            lv.getSelectionModel().clearSelection();
            detailRendezVous.clear();
            if(!rendezVousObservable.isEmpty()){
                lv.getSelectionModel().selectFirst();
            }

        }
    }

    @FXML
    void supprimerMedecin(ActionEvent event) {

        ListView<Medecin> lv = (ListView<Medecin>) listeMedecins;
        Medecin sel = lv.getSelectionModel().getSelectedItem();
        if (sel != null && gestionMedecins.supprimerMedecin(sel.getId())) {
                medecinsObservable.remove(sel);
                // Forcer la désélection puis relancer la sélection si possible
                lv.getSelectionModel().clearSelection();
                detailMedecin.clear();
                // Si la liste n'est pas vide, sélectionner le premier élément
                if (!medecinsObservable.isEmpty()) {
                    lv.getSelectionModel().selectFirst();
                }
            }

    }

    @FXML
    void supprimerMedicament(ActionEvent event) {
        ListView<Medicament> lv = (ListView<Medicament>) listeMedicaments;
        Medicament sel = lv.getSelectionModel().getSelectedItem();
        if (sel != null && gestionMedicaments.supprimerMedicament(sel.getId())) {
            medicamentsObservable.remove(sel);
            // Forcer la désélection puis relancer la sélection si possible
            lv.getSelectionModel().clearSelection();
            detailMedicament.clear();
            // Si la liste n'est pas vide, sélectionner le premier élément
            if (!medicamentsObservable.isEmpty()) {
                lv.getSelectionModel().selectFirst();
            }
        }

    }


    @FXML
    void supprimerPatient(ActionEvent event) {
    	ListView<Patient> lv = (ListView<Patient>) listePatients;
        Patient sel = lv.getSelectionModel().getSelectedItem();
        if (sel != null && gestionPatients.supprimerPatient(sel.getId())) {
            patientsObservable.remove(sel);
            // Forcer la désélection puis relancer la sélection si possible
            lv.getSelectionModel().clearSelection();
            detailPatient.clear();
            // Si la liste n'est pas vide, sélectionner le premier élément
            if (!patientsObservable.isEmpty()) {
                lv.getSelectionModel().selectFirst();
            }
        }
    }

}
