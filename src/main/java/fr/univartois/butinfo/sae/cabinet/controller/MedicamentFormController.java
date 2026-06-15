package fr.univartois.butinfo.sae.cabinet.controller;

import fr.univartois.butinfo.sae.cabinet.enumeration.Specialite;
import fr.univartois.butinfo.sae.cabinet.modele.Medecin;
import fr.univartois.butinfo.sae.cabinet.modele.Medicament;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Window;
import javafx.util.StringConverter;

public class MedicamentFormController {
    @FXML
    private Button cancelButton;

    @FXML
    private TextField descriptionField;

    @FXML
    private TextField nomField;

    @FXML
    private Button okButton;

    @FXML

    private TextField prixField;

    private Medicament result = null;



    @FXML
    void onCancel(ActionEvent event) {
        Window w = cancelButton.getScene().getWindow();
        if (w != null) w.hide();
    }

    public Medicament getResult() {
        return result;
    }




    @FXML
    void onOk(ActionEvent event) {
        String nom = nomField.getText().trim();
        String decription = descriptionField.getText().trim();
        double prix = Double.parseDouble(prixField.getText().trim());
        result = new Medicament(nom,decription,prix);
        // Fermer la fenêtre
        Window w = okButton.getScene().getWindow();
        if (w != null) w.hide();
    }

}
