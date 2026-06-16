package fr.univartois.butinfo.sae.cabinet.controller;

import javafx.scene.control.TextField;
import java.net.URL;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.ResourceBundle;

import fr.univartois.butinfo.sae.cabinet.modele.LignePrescription;
import fr.univartois.butinfo.sae.cabinet.modele.Medecin;
import fr.univartois.butinfo.sae.cabinet.modele.Medicament;
import fr.univartois.butinfo.sae.cabinet.modele.Ordonnance;
import fr.univartois.butinfo.sae.cabinet.modele.Patient;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.stage.Window;

public class OrdonnanceController {
	
	@FXML
	private TextField quantiteField;

	@FXML
	private TextField posologieField;

	@FXML
	private TextField dureeField;

	@FXML
	private TextField instructionsField;

	@FXML
    private Button okButton;
	
	@FXML
    private Button cancelButton;
	
	 @FXML
	 private ComboBox<Patient> patientComboBox;

	 @FXML
	 private ComboBox<Medecin> medecinComboBox;

	 @FXML
	 private ComboBox<Medicament> medicamentComboBox;

	 @FXML
	 private DatePicker dateEmissionPicker;

	 @FXML
	 private DatePicker dateValiditePicker;

	 @FXML
	 private TextField remarquesField;
	 
	 private Ordonnance result = null;
    
    public void setPatients(List<Patient> patients) {
        patientComboBox.getItems().setAll(patients);
    }

    public void setMedecins(List<Medecin> medecins) {
        medecinComboBox.getItems().setAll(medecins);
    }

    public void setMedicaments(List<Medicament> medicaments) {
        medicamentComboBox.getItems().setAll(medicaments);
    }
    
    @FXML
    void onCancel(ActionEvent event) {
        Window w = cancelButton.getScene().getWindow();
        if (w != null) w.hide();
    }

    public Ordonnance getResult() {
        return result;
    }
    
    @FXML
    public void onOk(ActionEvent event) {

        Medecin medecin = medecinComboBox.getValue();
        Patient patient = patientComboBox.getValue();
        LocalDate dateValidite = dateValiditePicker.getValue();
        String remarques = remarquesField.getText();

        Ordonnance ordonnance = new Ordonnance(
                medecin,
                patient,
                dateValidite,
                remarques
        );

        Medicament medicament = medicamentComboBox.getValue();

        LignePrescription ligne = new LignePrescription(
                medicament,
                Integer.parseInt(quantiteField.getText()),
                posologieField.getText(),
                Integer.parseInt(dureeField.getText()),
                instructionsField.getText()
        );

        ordonnance.ajouterPrescription(ligne);

        result = ordonnance;

        Window w = okButton.getScene().getWindow();
        if (w != null) {
            w.hide();
        }
    }
    
    
}