package fr.univartois.butinfo.sae.cabinet.controller;

import fr.univartois.butinfo.sae.cabinet.enumeration.Specialite;
import fr.univartois.butinfo.sae.cabinet.enumeration.StatutRendezVous;
import fr.univartois.butinfo.sae.cabinet.modele.Medecin;
import fr.univartois.butinfo.sae.cabinet.modele.Patient;
import fr.univartois.butinfo.sae.cabinet.modele.RendezVous;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Window;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static fr.univartois.butinfo.sae.cabinet.enumeration.StatutRendezVous.PLANIFIE;

public class RdvFormController {
    @FXML
    private Button cancelButton;

    @FXML
    private DatePicker dateChoice;

    @FXML
    private TextField hoursField;

    @FXML
    private ChoiceBox<Medecin> medcinChoice;

    @FXML
    private TextField motifField;

    @FXML
    private Button okButton;

    @FXML
    private ChoiceBox<Patient> patientChoice;
    @FXML
    private TextField dureeField;

    private RendezVous result=null;
    @FXML
    void onCancel(ActionEvent event) {
        Window w = cancelButton.getScene().getWindow();
        if (w != null) w.hide();
    }

    @FXML
    void onOk(ActionEvent event) {


        Medecin med = medcinChoice.getValue();
        Patient patient = patientChoice.getValue();
        LocalDate date = dateChoice.getValue();
        String motif=motifField.getText();
        int duree = Integer.parseInt(dureeField.getText());

        LocalTime time = LocalTime.parse(hoursField.getText(), DateTimeFormatter.ofPattern("HH:mm"));


        LocalDateTime dateHeure = LocalDateTime.of(date, time);
        this.result= new RendezVous(patient,med,dateHeure,duree,motif);

        Window w = okButton.getScene().getWindow();
        if (w != null) w.hide();

    }
    public void setMedecins(List<Medecin> medecins) {
        medcinChoice.getItems().addAll(medecins);
    }

    public void setPatients(List<Patient> patients) {
        patientChoice.getItems().addAll(patients);
    }
    public RendezVous getResult() {
        return result;
    }

}
