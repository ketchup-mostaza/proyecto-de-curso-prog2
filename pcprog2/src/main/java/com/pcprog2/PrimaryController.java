package com.pcprog2;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.pcprog2.models.AdultPatient;
import com.pcprog2.models.ChildPatient;
import com.pcprog2.models.OldPatient;
import com.pcprog2.models.Patient;
import com.pcprog2.models.misc.IntegrityException;

import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Dialog;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.input.MouseButton;

public class PrimaryController implements Initializable {

    @FXML
    private TableView<Patient> table;
    @FXML
    private TableColumn<Patient, String> columnType;
    @FXML
    private TableColumn<Patient, String> columnName;
    @FXML
    private TableColumn<Patient, String> columnIdNumber;

    @Override
    public void initialize(URL location, ResourceBundle bundle) {
        table.setRowFactory(table -> {
            var row = new TableRow<Patient>();
            row.setOnMouseClicked(ev -> {
                if (ev.getButton() == MouseButton.SECONDARY) {
                    var messages = App.getMessages();
                    var menuEdit = new MenuItem(messages.getString("ui.table.contextMenu.edit"));
                    var patient = table.getItems().get(row.getIndex());
                    menuEdit.setOnAction(arg0 -> {
                        try {
                            showEditPatientDialog(patient);
                        } catch (IOException e) {
                        }
                    });
                    var menuDelete = new MenuItem(messages.getString("ui.table.contextMenu.delete"));
                    menuDelete.setOnAction(arg0 -> table.getItems().remove(patient));
                    var contextMenu = new ContextMenu(menuEdit, menuDelete);
                    contextMenu.show((Node) ev.getSource(), ev.getScreenX(), ev.getScreenY());
                }
            });
            return row;
        });
        columnType.setCellValueFactory(patient ->

        {
            String key;
            if (patient.getValue() instanceof ChildPatient) {
                key = "ui.table.type.child";
            } else if (patient.getValue() instanceof AdultPatient) {
                key = "ui.table.type.adult";
            } else { // patient.getValue() instanceof OldPatient
                key = "ui.table.type.old";
            }
            return new SimpleStringProperty(App.getMessages().getString(key));
        });
        columnName.setCellValueFactory(patient -> patient.getValue().getNameProperty());
        columnIdNumber.setCellValueFactory(patient -> patient.getValue().getIdNumberProperty());
    }

    @FXML
    private void exitApp() {
        Platform.exit();
    }

    @FXML
    private void showAddPatientDialog() throws IOException {
        var dialog = new Dialog<ButtonType>();
        var messages = App.getMessages();
        dialog.setTitle(messages.getString("ui.dialogAddPatient.title"));
        var fxmlLoader = new FXMLLoader(PrimaryController.class.getResource("fxml/add_dialog.fxml"), messages);
        dialog.setDialogPane(fxmlLoader.load());
        DialogController controller = fxmlLoader.getController();
        boolean showDialog;
        do {
            showDialog = false;
            var result = dialog.showAndWait();
            if (result.isPresent() && result.get().getButtonData() == ButtonData.OK_DONE) {
                var type = controller.getChoiceBox().getValue();
                var name = controller.getName().getText();
                var idNumber = controller.getIdNumber().getText();
                try {
                    var items = table.getItems();
                    if (items.stream().anyMatch(p -> p.getNameProperty().getValue().equals(name))) {
                        throw new IntegrityException(messages.getString("models.table.nameExistsError"));
                    }
                    if (items.stream().anyMatch(p -> p.getIdNumberProperty().getValue().equals(idNumber))) {
                        throw new IntegrityException(messages.getString("models.table.idNumberExistsError"));
                    }
                    if (type.equals(messages.getString("ui.dialogAddPatient.child"))) {
                        items.add(new ChildPatient(name, idNumber));
                    } else if (type.equals(messages.getString("ui.dialogAddPatient.adult"))) {
                        items.add(new AdultPatient(name, idNumber));
                    } else { // %ui.dialogAddPatient.old
                        items.add(new OldPatient(name, idNumber));
                    }
                } catch (IntegrityException e) {
                    var alert = new Alert(AlertType.ERROR);
                    alert.setTitle(messages.getString("ui.dialogAddPatient.error.title"));
                    alert.setContentText(e.getMessage() + ".");
                    alert.showAndWait();
                    showDialog = true;
                }
            }
        } while (showDialog);
    }

    private void showEditPatientDialog(Patient patient) throws IOException {
        if (patient instanceof ChildPatient) {
            showEditChildPatientDialog((ChildPatient) patient);
        } else if (patient instanceof AdultPatient) {
            showEditAdultPatientDialog((AdultPatient) patient);
        } else { // patient instanceof OldPatient
            showEditOldPatientDialog((OldPatient) patient);
        }
    }

    private void showEditChildPatientDialog(ChildPatient patient) throws IOException {
        var dialog = new Dialog<ButtonType>();
        var messages = App.getMessages();
        dialog.setTitle(messages.getString("ui.dialogEditChildPatient.title"));
        var fxmlLoader = new FXMLLoader(PrimaryController.class.getResource("fxml/edit_child_dialog.fxml"), messages);
        dialog.setDialogPane(fxmlLoader.load());
        EditChildDialogController controller = fxmlLoader.getController();
        controller.getName().setText(patient.getNameProperty().getValue());
        controller.getIdNumber().setText(patient.getIdNumberProperty().getValue());
        boolean showDialog;
        do {
            showDialog = false;
            var result = dialog.showAndWait();
            if (result.isPresent() && result.get().getButtonData() == ButtonData.OK_DONE) {
                var name = controller.getName().getText();
                var idNumber = controller.getIdNumber().getText();
                try {
                    var items = table.getItems();
                    if (!patient.getNameProperty().getValue().equals(name)
                            && items.stream().anyMatch(p -> p.getNameProperty().getValue().equals(name))) {
                        throw new IntegrityException(messages.getString("models.table.nameExistsError"));
                    }
                    if (!patient.getIdNumberProperty().getValue().equals(idNumber)
                            && items.stream().anyMatch(p -> p.getIdNumberProperty().getValue().equals(idNumber))) {
                        throw new IntegrityException(messages.getString("models.table.idNumberExistsError"));
                    }
                    patient.setNameProperty(name);
                    patient.setIdNumberProperty(idNumber);
                } catch (IntegrityException e) {
                    var alert = new Alert(AlertType.ERROR);
                    alert.setTitle(messages.getString("ui.dialogEditChildPatient.error.title"));
                    alert.setContentText(e.getMessage() + ".");
                    alert.showAndWait();
                    showDialog = true;
                }
            }
        } while (showDialog);
    }

    private void showEditAdultPatientDialog(AdultPatient patient) throws IOException {
        var dialog = new Dialog<ButtonType>();
        var messages = App.getMessages();
        dialog.setTitle(messages.getString("ui.dialogEditAdultPatient.title"));
        var fxmlLoader = new FXMLLoader(PrimaryController.class.getResource("fxml/edit_adult_dialog.fxml"), messages);
        dialog.setDialogPane(fxmlLoader.load());
        EditAdultDialogController controller = fxmlLoader.getController();
        controller.getName().setText(patient.getNameProperty().getValue());
        controller.getIdNumber().setText(patient.getIdNumberProperty().getValue());
        boolean showDialog;
        do {
            showDialog = false;
            var result = dialog.showAndWait();
            if (result.isPresent() && result.get().getButtonData() == ButtonData.OK_DONE) {
                var name = controller.getName().getText();
                var idNumber = controller.getIdNumber().getText();
                try {
                    var items = table.getItems();
                    if (!patient.getNameProperty().getValue().equals(name)
                            && items.stream().anyMatch(p -> p.getNameProperty().getValue().equals(name))) {
                        throw new IntegrityException(messages.getString("models.table.nameExistsError"));
                    }
                    if (!patient.getIdNumberProperty().getValue().equals(idNumber)
                            && items.stream().anyMatch(p -> p.getIdNumberProperty().getValue().equals(idNumber))) {
                        throw new IntegrityException(messages.getString("models.table.idNumberExistsError"));
                    }
                    patient.setNameProperty(name);
                    patient.setIdNumberProperty(idNumber);
                } catch (IntegrityException e) {
                    var alert = new Alert(AlertType.ERROR);
                    alert.setTitle(messages.getString("ui.dialogEditAdultPatient.error.title"));
                    alert.setContentText(e.getMessage() + ".");
                    alert.showAndWait();
                    showDialog = true;
                }
            }
        } while (showDialog);
    }

    private void showEditOldPatientDialog(OldPatient patient) throws IOException {
        var dialog = new Dialog<ButtonType>();
        var messages = App.getMessages();
        dialog.setTitle(messages.getString("ui.dialogEditOldPatient.title"));
        var fxmlLoader = new FXMLLoader(PrimaryController.class.getResource("fxml/edit_old_dialog.fxml"), messages);
        dialog.setDialogPane(fxmlLoader.load());
        EditOldDialogController controller = fxmlLoader.getController();
        controller.getName().setText(patient.getNameProperty().getValue());
        controller.getIdNumber().setText(patient.getIdNumberProperty().getValue());
        boolean showDialog;
        do {
            showDialog = false;
            var result = dialog.showAndWait();
            if (result.isPresent() && result.get().getButtonData() == ButtonData.OK_DONE) {
                var name = controller.getName().getText();
                var idNumber = controller.getIdNumber().getText();
                try {
                    var items = table.getItems();
                    if (!patient.getNameProperty().getValue().equals(name)
                            && items.stream().anyMatch(p -> p.getNameProperty().getValue().equals(name))) {
                        throw new IntegrityException(messages.getString("models.table.nameExistsError"));
                    }
                    if (!patient.getIdNumberProperty().getValue().equals(idNumber)
                            && items.stream().anyMatch(p -> p.getIdNumberProperty().getValue().equals(idNumber))) {
                        throw new IntegrityException(messages.getString("models.table.idNumberExistsError"));
                    }
                    patient.setNameProperty(name);
                    patient.setIdNumberProperty(idNumber);
                } catch (IntegrityException e) {
                    var alert = new Alert(AlertType.ERROR);
                    alert.setTitle(messages.getString("ui.dialogEditOldPatient.error.title"));
                    alert.setContentText(e.getMessage() + ".");
                    alert.showAndWait();
                    showDialog = true;
                }
            }
        } while (showDialog);
    }

}