package com.pcprog2;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;

public class DialogController implements Initializable {

    @FXML
    private ChoiceBox<String> choiceBox;
    @FXML
    private TextField name;
    @FXML
    private TextField idNumber;
    @FXML
    private RadioButton sexFem;
    @FXML
    private RadioButton sexMasc;
    @FXML
    private TextField address;

    public ChoiceBox<String> getChoiceBox() {
        return choiceBox;
    }

    public TextField getName() {
        return name;
    }

    public TextField getIdNumber() {
        return idNumber;
    }

    public RadioButton getSexFem() {
        return sexFem;
    }

    public RadioButton getSexMasc() {
        return sexMasc;
    }

    public TextField getAddress() {
        return address;
    }

    @Override
    public void initialize(URL location, ResourceBundle bundle) {
        String[] choices = {
                bundle.getString("ui.dialogAddPatient.child"),
                bundle.getString("ui.dialogAddPatient.adult"),
                bundle.getString("ui.dialogAddPatient.old"),
        };
        choiceBox.setValue(choices[0]);
        choiceBox.getItems().setAll(choices);
    }

}