package com.pcprog2;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.pcprog2.models.misc.IntegrityException;
import com.pcprog2.models.misc.ResultsListCell;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonBar.ButtonData;

public class DialogController implements Initializable {

    private List<Node> variableNodes;
    private String lastChoice;
    private String[] choices = new String[3];
    private String[] diseases = new String[6];

    @FXML
    private ChoiceBox<String> choiceBox;
    @FXML
    private GridPane gridPane;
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
    private TextField childClinicNumber;
    private CheckBox childIsVaxxed;
    private CheckBox adultIsInProgram;
    private CheckBox adultSmokes;
    private CheckBox oldLivesAlone;
    private ChoiceBox<String> oldMainDisease;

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

    public TextField getChildClinicNumber() {
        return childClinicNumber;
    }

    public CheckBox getChildIsVaxxed() {
        return childIsVaxxed;
    }

    public CheckBox getAdultIsInProgram() {
        return adultIsInProgram;
    }

    public CheckBox getAdultSmokes() {
        return adultSmokes;
    }

    public CheckBox getOldLivesAlone() {
        return oldLivesAlone;
    }

    public ChoiceBox<String> getOldMainDisease() {
        return oldMainDisease;
    }

    @Override
    public void initialize(URL location, ResourceBundle bundle) {
        variableNodes = new ArrayList<>();
        choices[0] = bundle.getString("ui.dialogAddPatient.child");
        choices[1] = bundle.getString("ui.dialogAddPatient.adult");
        choices[2] = bundle.getString("ui.dialogAddPatient.old");
        choiceBox.setValue(choices[0]);
        choiceBox.getItems().setAll(choices);

        diseases[0] = bundle.getString("ui.dialog.diseases.none");
        diseases[1] = bundle.getString("ui.dialog.diseases.hypertension");
        diseases[2] = bundle.getString("ui.dialog.diseases.diabetes");
        diseases[3] = bundle.getString("ui.dialog.diseases.asthma");
        diseases[4] = bundle.getString("ui.dialog.diseases.heart");
        diseases[5] = bundle.getString("ui.dialog.diseases.other");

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
    private void changePatientType() {
        if (!choiceBox.getValue().equals(lastChoice)) {
            lastChoice = choiceBox.getValue();
            gridPane.getChildren().removeAll(variableNodes);
            variableNodes.clear();
            if (lastChoice.equals(choices[0])) {
                setChildPatientType();
            } else if (lastChoice.equals(choices[1])) {
                setAdultPatientType();
            } else { // lastChoice.equals(choices[2])
                setOldPatientType();
            }
        }
    }

    private void setChildPatientType() {
        var messages = App.getMessages();
        var childClinicNumberLabel = new Label(messages.getString("ui.dialog.childClinicNumber"));
        gridPane.add(childClinicNumberLabel, 0, 5);
        variableNodes.add(childClinicNumberLabel);
        childClinicNumber = new TextField();
        gridPane.add(childClinicNumber, 1, 5);
        variableNodes.add(childClinicNumber);
        var childIsVaxxedLabel = new Label(messages.getString("ui.dialog.childIsVaxxed"));
        gridPane.add(childIsVaxxedLabel, 0, 6);
        variableNodes.add(childIsVaxxedLabel);
        childIsVaxxed = new CheckBox();
        gridPane.add(childIsVaxxed, 1, 6);
        variableNodes.add(childIsVaxxed);
    }

    private void setAdultPatientType() {
        var messages = App.getMessages();
        var adultIsInProgramLabel = new Label(messages.getString("ui.dialog.adultIsInProgram"));
        gridPane.add(adultIsInProgramLabel, 0, 5);
        variableNodes.add(adultIsInProgramLabel);
        adultIsInProgram = new CheckBox();
        gridPane.add(adultIsInProgram, 1, 5);
        variableNodes.add(adultIsInProgram);
        var adultSmokesLabel = new Label(messages.getString("ui.dialog.adultSmokes"));
        gridPane.add(adultSmokesLabel, 0, 6);
        variableNodes.add(adultSmokesLabel);
        adultSmokes = new CheckBox();
        gridPane.add(adultSmokes, 1, 6);
        variableNodes.add(adultSmokes);
    }

    private void setOldPatientType() {
        var messages = App.getMessages();
        var oldLivesAloneLabel = new Label(messages.getString("ui.dialog.oldLivesAlone"));
        gridPane.add(oldLivesAloneLabel, 0, 5);
        variableNodes.add(oldLivesAloneLabel);
        oldLivesAlone = new CheckBox();
        gridPane.add(oldLivesAlone, 1, 5);
        variableNodes.add(oldLivesAlone);
        var oldMainDiseaseLabel = new Label(messages.getString("ui.dialog.oldMainDisease"));
        gridPane.add(oldMainDiseaseLabel, 0, 6);
        variableNodes.add(oldMainDiseaseLabel);
        oldMainDisease = new ChoiceBox<>();
        oldMainDisease.getItems().setAll(diseases);
        oldMainDisease.setValue(diseases[0]);
        gridPane.add(oldMainDisease, 1, 6);
        variableNodes.add(oldMainDisease);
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
                    alert.setHeaderText(messages.getString("ui.dialogAddResult.error.header"));
                    alert.setContentText(e.getMessage());
                    alert.showAndWait();
                    showDialog = true;
                }
            }
        } while (showDialog);
    }

}