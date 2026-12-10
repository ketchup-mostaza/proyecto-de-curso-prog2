package com.pcprog2;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;

@SuppressWarnings("unused")
public class EditOldDialogController extends EditDialogController implements Initializable {

    @FXML
    private CheckBox livesAlone;
    @FXML
    private ChoiceBox<String> mainDisease;

    public CheckBox getLivesAlone() {
        return livesAlone;
    }

    public ChoiceBox<String> getMainDisease() {
        return mainDisease;
    }

    @Override
    public void initialize(URL location, ResourceBundle bundle) {
        String[] diseases = {
                bundle.getString("ui.dialog.diseases.none"),
                bundle.getString("ui.dialog.diseases.hypertension"),
                bundle.getString("ui.dialog.diseases.diabetes"),
                bundle.getString("ui.dialog.diseases.asthma"),
                bundle.getString("ui.dialog.diseases.heart"),
                bundle.getString("ui.dialog.diseases.other")
        };
        mainDisease.getItems().setAll(diseases);
    }

}