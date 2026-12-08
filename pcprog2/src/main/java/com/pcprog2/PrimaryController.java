package com.pcprog2;

import java.io.IOException;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;

public class PrimaryController {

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