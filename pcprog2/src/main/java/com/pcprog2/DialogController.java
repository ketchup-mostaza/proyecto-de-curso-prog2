package com.pcprog2;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.pcprog2.models.misc.IntegrityException;
import com.pcprog2.models.misc.ResultsListCell;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Dialog;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseButton;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonBar.ButtonData;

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
    @FXML
    private ListView<Integer> results;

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

    public ListView<Integer> getResults() {
        return results;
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
        results.setCellFactory(list -> {
            var cell = new ResultsListCell();
            cell.setOnMouseClicked(ev -> {
                if (ev.getButton() == MouseButton.SECONDARY) {
                    var menuDelete = new MenuItem(bundle.getString("ui.dialog.results.contextMenu.delete"));
                    menuDelete.setOnAction(arg0 -> list.getItems().remove(cell.getIndex()));
                    var contextMenu = new ContextMenu(menuDelete);
                    contextMenu.show((Node) ev.getSource(), ev.getScreenX(), ev.getScreenY());
                }
            });
            return cell;
        });
    }

    @FXML
    private void addResult() throws IOException {
        var dialog = new Dialog<ButtonType>();
        var messages = App.getMessages();
        dialog.setTitle(messages.getString("ui.dialogAddResult.title"));
        var fxmlLoader = new FXMLLoader(DialogController.class.getResource("fxml/add_result_dialog.fxml"), messages);
        dialog.setDialogPane(fxmlLoader.load());
        AddResultDialogController controller = fxmlLoader.getController();
        var controllerResult = controller.getResult();
        boolean showDialog;
        do {
            showDialog = false;
            var result = dialog.showAndWait();
            if (result.isPresent() && result.get().getButtonData() == ButtonData.OK_DONE) {
                try {
                    var value = controllerResult.getValue();
                    if (value < 0 || value > 100) {
                        throw new IntegrityException(messages.getString("models.patients.invalidResultError"));
                    }
                    results.getItems().add(value);
                } catch (IntegrityException e) {
                    var alert = new Alert(AlertType.ERROR);
                    alert.setTitle(messages.getString("ui.dialogAddResult.error.title"));
                    alert.setContentText(e.getMessage());
                    alert.showAndWait();
                    showDialog = true;
                }
            }
        } while (showDialog);
    }

}