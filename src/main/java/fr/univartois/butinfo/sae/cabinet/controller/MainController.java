package fr.univartois.butinfo.sae.cabinet.controller;

import fr.univartois.butinfo.sae.cabinet.enumeration.Specialite;
import fr.univartois.butinfo.sae.cabinet.modele.Medecin;
import fr.univartois.butinfo.sae.cabinet.modele.Patient;
import fr.univartois.butinfo.sae.cabinet.service.GestionMedecins;
import fr.univartois.butinfo.sae.cabinet.service.GestionPatients;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;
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
    private GestionMedecins gestionMedecins = new GestionMedecins();
    private ObservableList<Medecin> medecinsObservable = FXCollections.observableArrayList();

    
    private GestionPatients gestionPatients = new GestionPatients();
    private ObservableList<Patient> patientObservable = FXCollections.observableArrayList();
    
    @FXML
    public void initialize() {
        // Associer la liste observable au ListView et afficher le nom complet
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
        
        ListView<Patient> lvPatient = (ListView<Patient>) listePatients;
        lvPatient.setItems(patientObservable);
        lvPatient.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(Patient item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getNomComplet());
            }
        });

        
        patientObservable.addAll(gestionPatients.listerTousLesPatients());

        // Lorsqu'on sélectionne un médecin, afficher ses détails
        lvPatient.getSelectionModel().selectedItemProperty().addListener((obs, oldV, newV) -> {
            if (newV == null) {
                detailPatient.clear();
            } else {
            	detailPatient.setText(newV.toString());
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
            

            var cssResource = getClass().getResource("/fr.univartois.butinfo.sae.cabinet.css/style.css");
            if (cssResource != null) {
                scene.getStylesheets().add(cssResource.toExternalForm());
            }
            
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
    void ajouterMedicament(ActionEvent event) {

    }

    @FXML
    void ajouterOrdonnance(ActionEvent event) {

    }

    @FXML
    void ajouterPatient(ActionEvent event) throws IOException {
    	System.out.println("cc");
    	FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr.univartois.butinfo.sae.cabinet.view/view-patient-form.fxml"));

        Parent root = loader.load();
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Ajouter un médecin");
        Scene scene = new Scene(root);
        

        var cssResource = getClass().getResource("/fr.univartois.butinfo.sae.cabinet.css/style.css");
        if (cssResource != null) {
            scene.getStylesheets().add(cssResource.toExternalForm());
        }
        
        stage.setScene(scene);
        stage.showAndWait();
        // Récupérer le résultat depuis le contrôleur
        fr.univartois.butinfo.sae.cabinet.controller.PatientFormControler ctrl = loader.getController();
        Patient m = ctrl.getResult();
        if (m != null) {
            gestionPatients.ajouterPatient(m);
            patientObservable.add(m);
        }
    }

    @FXML
    void ajouterRendezVous(ActionEvent event) {

    }

    @FXML
    void annulerRendezVous(ActionEvent event) {

    }

    @FXML
    void supprimerMedecin(ActionEvent event) {

        ListView<Medecin> lv = (ListView<Medecin>) listeMedecins;
        Medecin sel = lv.getSelectionModel().getSelectedItem();
        if (gestionMedecins.supprimerMedecin(sel.getId())) {
                medecinsObservable.remove(sel);
                detailMedecin.clear();
            }

    }

    @FXML
    void supprimerMedicament(ActionEvent event) {

    }

    @FXML
    void supprimerOrdonnance(ActionEvent event) {

    }

    @FXML
    void supprimerPatient(ActionEvent event) {
    	ListView<Patient> lv = (ListView<Patient>) listePatients;
        Patient sel = lv.getSelectionModel().getSelectedItem();
        if (gestionPatients.supprimerPatient(sel.getId())) {
                patientObservable.remove(sel);
                detailPatient.clear();
            }
    }

}
