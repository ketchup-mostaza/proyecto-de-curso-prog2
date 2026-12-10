package com.pcprog2;

import java.net.URL;
import java.util.ResourceBundle;

import com.pcprog2.models.ChronicDisease;
import com.pcprog2.models.OldPatient;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class OldInfoDialogController implements Initializable {

    @FXML
    private Label number;
    @FXML
    private TableView<OldPatient> table;
    @FXML
    private TableColumn<OldPatient, String> columnName;
    @FXML
    private TableColumn<OldPatient, String> columnMainDisease;

    public Label getNumber() {
        return number;
    }

    public TableView<OldPatient> getTable() {
        return table;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        columnName.setCellValueFactory(p -> p.getValue().getName().getProperty());
        columnMainDisease.setCellValueFactory(p -> {
            var key = switch (p.getValue().getChronicDisease()) {
                case ChronicDisease.NONE -> "ui.dialog.diseases.none";
                case ChronicDisease.HYPERTENSION -> "ui.dialog.diseases.hypertension";
                case ChronicDisease.DIABETES -> "ui.dialog.diseases.diabetes";
                case ChronicDisease.ASTHMA -> "ui.dialog.diseases.asthma";
                case ChronicDisease.HEART_DISEASE -> "ui.dialog.diseases.heart";
                default -> "ui.dialog.diseases.other";
            };
            return new SimpleStringProperty(resources.getString(key));
        });
    }

}