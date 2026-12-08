package com.pcprog2;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.pcprog2.models.Patient;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class PrimaryController implements Initializable {

    @FXML
    private TableView<Patient> table;
    @FXML
    private TableColumn<Patient, String> columnName;
    @FXML
    private TableColumn<Patient, String> columnIdNumber;

    @Override
    public void initialize(URL location, ResourceBundle bundle) {
        columnName.setCellValueFactory(patient -> patient.getValue().getNameProperty());
        columnIdNumber.setCellValueFactory(patient -> patient.getValue().getIdNumberProperty());
    }

    private static Parent loadFXML(String fxml) throws IOException {
        var fxmlLoader = new FXMLLoader(PrimaryController.class.getResource("fxml/" + fxml + ".fxml"),
                App.getMessages());
        return fxmlLoader.load();
    }

    @FXML
    private void exitApp() {
        Platform.exit();
    }

    @FXML
    private void showAddPatientDialog() throws IOException {
        var dialog = new Dialog<ButtonType>();
        dialog.setTitle(App.getMessages().getString("ui.dialogAddPatient.title"));
        dialog.setDialogPane((DialogPane) loadFXML("add_dialog"));
        dialog.showAndWait();
    }

}