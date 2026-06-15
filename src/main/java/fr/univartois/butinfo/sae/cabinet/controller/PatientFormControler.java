package fr.univartois.butinfo.sae.cabinet.controller;

import java.time.LocalDate;

import fr.univartois.butinfo.sae.cabinet.enumeration.Specialite;
import fr.univartois.butinfo.sae.cabinet.modele.Medecin;
import fr.univartois.butinfo.sae.cabinet.modele.Patient;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Window;

public class PatientFormControler {
    @FXML
    private TextField nomField;
    @FXML
    private TextField prenomField;
    @FXML
    private TextField telField;
    @FXML
    private TextField emailField;
    
    @FXML 
    private TextField adresseField;
    
    @FXML
    private DatePicker anniversaireField;
    @FXML
    private TextField numeroField;

    @FXML
    private TextField tarifField;
    @FXML
    private Button okButton;
    @FXML
    private Button cancelButton;

    private Patient result = null;


    @FXML
    void onOk() {
        String nom = nomField.getText().trim();
        String prenom = prenomField.getText().trim();
        String numero = numeroField.getText().trim();
        String adresse = adresseField.getText().trim();

        LocalDate date = anniversaireField.getValue();

        double tarif = 0.75;
        if (!tarifField.getText().trim().isEmpty()) {
            tarif = Double.parseDouble(tarifField.getText().trim());
        }

        result = new Patient(
                nom,
                prenom,
                telField.getText().trim(),
                emailField.getText().trim(),
                adresse,
                date,
                numero,
                tarif
        );

        Window w = okButton.getScene().getWindow();
        if (w != null) {
            w.hide();
        }
    }

    @FXML
    void onCancel() {
        Window w = cancelButton.getScene().getWindow();
        if (w != null) w.hide();
    }

    public Patient getResult() {
        return result;
    }
}

