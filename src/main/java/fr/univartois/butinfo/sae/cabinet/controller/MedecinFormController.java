package fr.univartois.butinfo.sae.cabinet.controller;

import fr.univartois.butinfo.sae.cabinet.enumeration.Specialite;
import fr.univartois.butinfo.sae.cabinet.modele.Medecin;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Window;
import javafx.util.StringConverter;

public class MedecinFormController {
    @FXML
    private TextField nomField;
    @FXML
    private TextField prenomField;
    @FXML
    private TextField telField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField ordreField;
    @FXML
    private ChoiceBox<Specialite> specialiteChoice;
    @FXML
    private TextField tarifField;
    @FXML
    private Button okButton;
    @FXML
    private Button cancelButton;

    private Medecin result = null;

    @FXML
    public void initialize() {
        specialiteChoice.getItems().addAll(Specialite.values());
        specialiteChoice.getSelectionModel().selectFirst();
        
        // Utiliser un StringConverter pour afficher les spécialités correctement
        specialiteChoice.setConverter(new StringConverter<>() {
            @Override
            public String toString(Specialite specialite) {
                return specialite != null ? specialite.getLibelle() : "";
            }

            @Override
            public Specialite fromString(String string) {
                return Specialite.valueOf(string);
            }
        });
    }

    @FXML
    void onOk() {
        String nom = nomField.getText().trim();
        String prenom = prenomField.getText().trim();
        String numeroOrdre = ordreField.getText().trim();
        double tarif = 30.0;
        if (!tarifField.getText().trim().isEmpty()) tarif = Double.parseDouble(tarifField.getText().trim());
        Specialite spec = specialiteChoice.getValue();
        result = new Medecin(nom, prenom, telField.getText().trim(), emailField.getText().trim(), numeroOrdre, spec, tarif);
        // Fermer la fenêtre
        Window w = okButton.getScene().getWindow();
        if (w != null) w.hide();
    }

    @FXML
    void onCancel() {
        Window w = cancelButton.getScene().getWindow();
        if (w != null) w.hide();
    }

    public Medecin getResult() {
        return result;
    }
}

