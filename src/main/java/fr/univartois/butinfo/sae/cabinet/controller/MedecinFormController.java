package fr.univartois.butinfo.sae.cabinet.controller;

import fr.univartois.butinfo.sae.cabinet.enumeration.Specialite;
import fr.univartois.butinfo.sae.cabinet.modele.Medecin;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Window;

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
    }

    @FXML
    void onOk() {
        String nom = nomField.getText().trim();
        String prenom = prenomField.getText().trim();
        String numeroOrdre = ordreField.getText().trim();
        if (nom.isEmpty() || prenom.isEmpty() || numeroOrdre.isEmpty()) {
            Alert a = new Alert(Alert.AlertType.ERROR, "Les champs Nom, Prénom et N° Ordre sont requis.", ButtonType.OK);
            a.showAndWait();
            return;
        }
        double tarif = 30.0;
        try {
            if (!tarifField.getText().trim().isEmpty()) tarif = Double.parseDouble(tarifField.getText().trim());
        } catch (NumberFormatException e) {
            Alert a = new Alert(Alert.AlertType.ERROR, "Le tarif doit être un nombre.", ButtonType.OK);
            a.showAndWait();
            return;
        }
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

