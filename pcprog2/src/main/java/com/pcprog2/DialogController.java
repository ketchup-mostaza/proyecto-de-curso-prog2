package com.pcprog2;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;

public class DialogController implements Initializable {

    @FXML
    private ChoiceBox<String> choiceBox;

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