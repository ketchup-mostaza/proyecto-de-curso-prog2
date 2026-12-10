package com.pcprog2;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.URL;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

import com.pcprog2.models.Address;
import com.pcprog2.models.AdultPatient;
import com.pcprog2.models.ChildPatient;
import com.pcprog2.models.ChronicDisease;
import com.pcprog2.models.ClinicNumber;
import com.pcprog2.models.IdNumber;
import com.pcprog2.models.Name;
import com.pcprog2.models.OldPatient;
import com.pcprog2.models.Patient;
import com.pcprog2.models.Results;
import com.pcprog2.models.Sex;
import com.pcprog2.models.Sex.SexKind;
import com.pcprog2.models.misc.IntegrityException;
import com.pcprog2.models.misc.State;

import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Dialog;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.input.MouseButton;
import javafx.stage.FileChooser;

public class PrimaryController implements Initializable {

    @FXML
    private RadioMenuItem languageSpanish;
    @FXML
    private RadioMenuItem languageEnglish;
    @FXML
    private TableView<Patient> table;
    @FXML
    private TableColumn<Patient, String> columnType;
    @FXML
    private TableColumn<Patient, String> columnName;
    @FXML
    private TableColumn<Patient, String> columnIdNumber;
    @FXML
    private TableColumn<Patient, String> columnSex;
    @FXML
    private TableColumn<Patient, String> columnRank;

    private static List<Patient> ranking;
    private HashMap<Patient, StringProperty> rankProperties;

    public RadioMenuItem getLanguageSpanish() {
        return languageSpanish;
    }

    public RadioMenuItem getLanguageEnglish() {
        return languageEnglish;
    }

    @Override
    public void initialize(URL location, ResourceBundle bundle) {
        rankProperties = new HashMap<>();
        App.getPatients().addListener(new ListChangeListener<Patient>() {

            @Override
            public void onChanged(Change<? extends Patient> arg0) {
                while (arg0.next()) {
                    if (arg0.wasAdded()) {
                        for (var patient : arg0.getAddedSubList()) {
                            patient.getResults().getList().addListener(new ListChangeListener<Integer>() {

                                @Override
                                public void onChanged(Change<? extends Integer> arg0) {
                                    calculateRanking();
                                }

                            });
                            rankProperties.put(patient, new SimpleStringProperty());
                        }
                    } else if (arg0.wasRemoved()) {
                        for (var patient : arg0.getRemoved()) {
                            rankProperties.remove(patient);
                        }
                    }
                }
                calculateRanking();
            }

        });
        table.setItems(App.getPatients());
        table.setRowFactory(table -> {
            var row = new TableRow<Patient>();
            row.setOnMouseClicked(ev -> {
                if (row.getItem() != null && ev.getButton() == MouseButton.SECONDARY) {
                    var menuEdit = new MenuItem(bundle.getString("ui.table.contextMenu.edit"));
                    var patient = table.getItems().get(row.getIndex());
                    menuEdit.setOnAction(arg0 -> {
                        try {
                            showEditPatientDialog(patient);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    });
                    var menuDelete = new MenuItem(bundle.getString("ui.table.contextMenu.delete"));
                    menuDelete.setOnAction(arg0 -> table.getItems().remove(patient));
                    var contextMenu = new ContextMenu(menuEdit, menuDelete);
                    contextMenu.show((Node) ev.getSource(), ev.getScreenX(), ev.getScreenY());
                }
            });
            return row;
        });
        columnType.setCellValueFactory(patient -> {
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
        columnName.setCellValueFactory(patient -> patient.getValue().getName().getProperty());
        columnIdNumber.setCellValueFactory(patient -> patient.getValue().getIdNumber().getProperty());
        columnSex.setCellValueFactory(patient -> patient.getValue().getSex().getProperty());
        columnRank.setCellValueFactory(patient -> rankProperties.get(patient.getValue()));
    }

    private void calculateRanking() {
        ranking = App.getPatients().stream().sorted(new Comparator<Patient>() {

            @Override
            public int compare(Patient o1, Patient o2) {
                var avg1 = o1.getResults().getAverage();
                var avg2 = o2.getResults().getAverage();
                if (avg1 < avg2) {
                    return 1;
                } else if (avg1 > avg2) {
                    return -1;
                } else {
                    return 0;
                }
            }

        }).toList();
        rankProperties.forEach((patient, property) -> property.setValue(ranking.indexOf(patient) + 1 + ""));
    }

    @FXML
    private void importData() {
        var fileChooser = new FileChooser();
        var selectedFile = fileChooser.showOpenDialog(App.getScene().getWindow());
        if (selectedFile != null) {
            try {
                var fileInputStream = new FileInputStream(selectedFile);
                var objectInputStream = new ObjectInputStream(fileInputStream);
                var state = (State) objectInputStream.readObject();
                objectInputStream.close();
                fileInputStream.close();
                var patients = state.toPatientsList();
                App.getPatients().setAll(patients);
            } catch (IOException e) {
                var alert = new Alert(AlertType.ERROR);
                var messages = App.getMessages();
                alert.setTitle(messages.getString("ui.importData.error.title"));
                alert.setHeaderText(messages.getString("ui.importData.error.header"));
                alert.setContentText(messages.getString("ui.importData.error.info") + " " + e.getMessage());
                alert.showAndWait();
            } catch (ClassNotFoundException e) {
                var alert = new Alert(AlertType.ERROR);
                var messages = App.getMessages();
                alert.setTitle(messages.getString("ui.importData.error.title"));
                alert.setHeaderText(messages.getString("ui.importData.error.header"));
                alert.setContentText(messages.getString("ui.importData.error.info") + " " + e.getMessage());
                alert.showAndWait();
            } catch (IntegrityException e) {
                var alert = new Alert(AlertType.ERROR);
                var messages = App.getMessages();
                alert.setTitle(messages.getString("ui.importData.error.title"));
                alert.setHeaderText(messages.getString("ui.importData.error.header"));
                alert.setContentText(messages.getString("ui.importData.error.load.info") + " " + e.getMessage());
                alert.showAndWait();
            }
        }
    }

    @FXML
    private void exportData() {
        var fileChooser = new FileChooser();
        var selectedFile = fileChooser.showSaveDialog(App.getScene().getWindow());
        if (selectedFile != null) {
            var state = new State(App.getPatients());
            try {
                var fileOutputStream = new FileOutputStream(selectedFile);
                var objectOutputStream = new ObjectOutputStream(fileOutputStream);
                objectOutputStream.writeObject(state);
                objectOutputStream.close();
                fileOutputStream.close();
            } catch (IOException e) {
                var alert = new Alert(AlertType.ERROR);
                var messages = App.getMessages();
                alert.setTitle(messages.getString("ui.exportData.error.title"));
                alert.setHeaderText(messages.getString("ui.exportData.error.header"));
                alert.setContentText(messages.getString("ui.exportData.error.info") + " " + e.getMessage());
                alert.showAndWait();
            }
        }
    }

    @FXML
    private void switchLanguageToSpanish() throws IOException {
        App.setRoot(Locale.forLanguageTag("es"));
    }

    @FXML
    private void switchLanguageToEnglish() throws IOException {
        App.setRoot(Locale.ENGLISH);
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
                try {
                    var type = controller.getChoiceBox().getValue();
                    var name = new Name(controller.getName().getText());
                    var idNumber = new IdNumber(controller.getIdNumber().getText());
                    var address = new Address(controller.getAddress().getText());
                    var results = new Results();
                    SexKind sexKind;
                    if (controller.getSexFem().isSelected()) {
                        sexKind = SexKind.FEM;
                    } else if (controller.getSexMasc().isSelected()) {
                        sexKind = SexKind.MASC;
                    } else {
                        throw new IntegrityException(messages.getString("ui.dialogAddPatient.error.sexUnselected"));
                    }
                    var items = table.getItems();
                    if (items.stream().anyMatch(p -> p.getName().equals(name))) {
                        throw new IntegrityException(messages.getString("models.table.nameExistsError"));
                    }
                    if (items.stream().anyMatch(p -> p.getIdNumber().equals(idNumber))) {
                        throw new IntegrityException(messages.getString("models.table.idNumberExistsError"));
                    }
                    results.addAll(controller.getResults().getItems());
                    if (type.equals(messages.getString("ui.dialogAddPatient.child"))) {
                        int clinicNumber;
                        try {
                            clinicNumber = Integer.parseInt(controller.getChildClinicNumber().getText());
                        } catch (NumberFormatException e) {
                            throw new IntegrityException(
                                    messages.getString("models.patient.child.invalidClinicNumberError"));
                        }
                        var isVaxxed = controller.getChildIsVaxxed().isSelected();
                        var patient = new ChildPatient(name, idNumber, new Sex(sexKind), address, results,
                                new ClinicNumber(clinicNumber), isVaxxed);
                        items.add(patient);
                    } else if (type.equals(messages.getString("ui.dialogAddPatient.adult"))) {
                        var isInProgram = controller.getAdultIsInProgram().isSelected();
                        var smokes = controller.getAdultSmokes().isSelected();
                        var patient = new AdultPatient(name, idNumber, new Sex(sexKind), address, results, isInProgram,
                                smokes);
                        items.add(patient);
                    } else { // %ui.dialogAddPatient.old
                        var livesAlone = controller.getOldLivesAlone().isSelected();
                        var controllerMainDisease = controller.getOldMainDisease().getValue();
                        ChronicDisease chronicDisease;
                        if (controllerMainDisease.equals(messages.getString("ui.dialog.diseases.none"))) {
                            chronicDisease = ChronicDisease.NONE;
                        } else if (controllerMainDisease
                                .equals(messages.getString("ui.dialog.diseases.hypertension"))) {
                            chronicDisease = ChronicDisease.HYPERTENSION;
                        } else if (controllerMainDisease.equals(messages.getString("ui.dialog.diseases.diabetes"))) {
                            chronicDisease = ChronicDisease.DIABETES;
                        } else if (controllerMainDisease.equals(messages.getString("ui.dialog.diseases.asthma"))) {
                            chronicDisease = ChronicDisease.ASTHMA;
                        } else if (controllerMainDisease.equals(messages.getString("ui.dialog.diseases.heart"))) {
                            chronicDisease = ChronicDisease.HEART_DISEASE;
                        } else {
                            chronicDisease = ChronicDisease.OTHER;
                        }
                        var patient = new OldPatient(name, idNumber, new Sex(sexKind), address, results, livesAlone,
                                chronicDisease);
                        items.add(patient);
                    }
                } catch (IntegrityException e) {
                    var alert = new Alert(AlertType.ERROR);
                    alert.setTitle(messages.getString("ui.dialogAddPatient.error.title"));
                    alert.setHeaderText(messages.getString("ui.dialogAddPatient.error.header"));
                    alert.setContentText(e.getMessage());
                    alert.showAndWait();
                    showDialog = true;
                }
            }
        } while (showDialog);
    }

    @FXML
    private void showAverageChildAge() {
        var messages = App.getMessages();
        var alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(messages.getString("ui.showAverageChildAge.title"));
        alert.setHeaderText(messages.getString("ui.showAverageChildAge.header"));
        var patients = App.getPatients().stream().filter(p -> p instanceof ChildPatient).toList();
        var averageAge = patients.stream().map(p -> ((ChildPatient) p).getIdNumber().getAge().getYears())
                .reduce((a, b) -> a + b).map(p -> p / patients.size()).orElse(0);
        alert.setContentText(
                messages.getString(averageAge == 1 ? "ui.showAverageChildAge.fmt" : "ui.showAverageChildAgeMany.fmt")
                        .formatted(averageAge));
        alert.showAndWait();
    }

    @FXML
    private void showVaxxedChildren() throws IOException {
        var dialog = new Dialog<ButtonType>();
        var messages = App.getMessages();
        dialog.setTitle(messages.getString("ui.showVaxxedChildren.title"));
        var fxmlLoader = new FXMLLoader(PrimaryController.class.getResource("fxml/vaxxed_children_dialog.fxml"),
                messages);
        dialog.setDialogPane(fxmlLoader.load());
        List<ChildPatient> patients = App.getPatients().stream()
                .filter(p -> p instanceof ChildPatient && ((ChildPatient) p).getIsVaxxed()).map(p -> (ChildPatient) p)
                .toList();
        VaxxedChildrenDialogController controller = fxmlLoader.getController();
        controller.getHeader().setText(messages.getString("ui.showVaxxedChildren.fmt").formatted(patients.size()));
        controller.getPatients().getItems()
                .setAll(patients.stream().map(p -> p.getName().getProperty().getValue()).toList());
        dialog.showAndWait();
    }

    @FXML
    private void showAverageAdultResults() {
        var messages = App.getMessages();
        var alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(messages.getString("ui.showAverageAdultResults.title"));
        alert.setHeaderText(messages.getString("ui.showAverageAdultResults.header"));
        var patients = App.getPatients().stream()
                .filter(p -> p instanceof AdultPatient && ((AdultPatient) p).getIsInProgram()).toList();
        var averageResults = patients.stream().map(p -> ((AdultPatient) p).getResults().getAverage())
                .reduce((a, b) -> a + b).map(p -> p / patients.size()).orElse(0.0);
        alert.setContentText(messages.getString("ui.showAverageAdultResults.fmt").formatted(averageResults));
        alert.showAndWait();
    }

    @FXML
    private void showOldInfo() throws IOException {
        var dialog = new Dialog<ButtonType>();
        var messages = App.getMessages();
        dialog.setTitle(messages.getString("ui.showOldInfo.title"));
        var fxmlLoader = new FXMLLoader(PrimaryController.class.getResource("fxml/old_info_dialog.fxml"),
                messages);
        dialog.setDialogPane(fxmlLoader.load());
        List<OldPatient> patients = App.getPatients().stream()
                .filter(p -> p instanceof OldPatient && ((OldPatient) p).getLivesAlone()).map(p -> (OldPatient) p)
                .toList();
        OldInfoDialogController controller = fxmlLoader.getController();
        controller.getNumber().setText(messages.getString("ui.showOldInfo.number.fmt").formatted(patients.size()));
        controller.getTable().getItems().setAll(patients);
        dialog.showAndWait();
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
        var controllerName = controller.getName();
        var controllerIdNumber = controller.getIdNumber();
        var controllerSexFem = controller.getSexFem();
        var controllerSexMasc = controller.getSexMasc();
        var controllerAddress = controller.getAddress();
        var controllerResults = controller.getResults().getItems();
        var controllerClinicNumber = controller.getClinicNumber();
        var controllerIsVaxxed = controller.getIsVaxxed();
        controllerName.setText(patient.getName().getProperty().getValue());
        controllerIdNumber.setText(patient.getIdNumber().getProperty().getValue());
        if (patient.getSex().getKind() == SexKind.FEM) {
            controllerSexFem.setSelected(true);
        } else {
            controllerSexMasc.setSelected(true);
        }
        controllerAddress.setText(patient.getAddress().getProperty().getValue());
        controllerResults.addAll(patient.getResults().getList());
        controllerClinicNumber.setText(patient.getClinicNumber().getValue() + "");
        controllerIsVaxxed.setSelected(patient.getIsVaxxed());
        boolean showDialog;
        do {
            showDialog = false;
            var result = dialog.showAndWait();
            if (result.isPresent() && result.get().getButtonData() == ButtonData.OK_DONE) {
                try {
                    var name = new Name(controllerName.getText());
                    var idNumber = new IdNumber(controllerIdNumber.getText());
                    SexKind sexKind;
                    if (controllerSexFem.isSelected()) {
                        sexKind = SexKind.FEM;
                    } else {
                        sexKind = SexKind.MASC;
                    }
                    var address = new Address(controllerAddress.getText());
                    var results = new Results();
                    results.setAll(controllerResults);
                    ClinicNumber clinicNumber;
                    try {
                        var number = Integer.parseInt(controllerClinicNumber.getText());
                        clinicNumber = new ClinicNumber(number);
                    } catch (NumberFormatException e) {
                        throw new IntegrityException(
                                messages.getString("models.patient.child.invalidClinicNumberError"));
                    }
                    var items = table.getItems();
                    if (!patient.getName().getProperty().getValue().equals(name.getProperty().getValue())
                            && items.stream().anyMatch(
                                    p -> p.getName().getProperty().getValue().equals(name.getProperty().getValue()))) {
                        throw new IntegrityException(messages.getString("models.table.nameExistsError"));
                    }
                    if (!patient.getIdNumber().getProperty().getValue().equals(idNumber.getProperty().getValue())
                            && items.stream().anyMatch(p -> p.getIdNumber().getProperty().getValue()
                                    .equals(idNumber.getProperty().getValue()))) {
                        throw new IntegrityException(messages.getString("models.table.idNumberExistsError"));
                    }
                    patient.setName(name);
                    patient.setIdNumber(idNumber);
                    patient.getSex().setKind(sexKind);
                    patient.setAddress(address);
                    patient.setResults(results);
                    patient.setClinicNumber(clinicNumber);
                    patient.setIsVaxxed(controller.getIsVaxxed().isSelected());
                } catch (IntegrityException e) {
                    var alert = new Alert(AlertType.ERROR);
                    alert.setTitle(messages.getString("ui.dialogEditChildPatient.error.title"));
                    alert.setHeaderText(messages.getString("ui.dialogEditChildPatient.error.header"));
                    alert.setContentText(e.getMessage());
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
        var controllerName = controller.getName();
        var controllerIdNumber = controller.getIdNumber();
        var controllerSexFem = controller.getSexFem();
        var controllerSexMasc = controller.getSexMasc();
        var controllerAddress = controller.getAddress();
        var controllerResults = controller.getResults().getItems();
        var controllerIsInProgram = controller.getIsInProgram();
        var controllerSmokes = controller.getSmokes();
        controllerName.setText(patient.getName().getProperty().getValue());
        controllerIdNumber.setText(patient.getIdNumber().getProperty().getValue());
        if (patient.getSex().getKind() == SexKind.FEM) {
            controllerSexFem.setSelected(true);
        } else {
            controllerSexMasc.setSelected(true);
        }
        controllerAddress.setText(patient.getAddress().getProperty().getValue());
        controllerResults.addAll(patient.getResults().getList());
        controllerIsInProgram.setSelected(patient.getIsInProgram());
        controllerSmokes.setSelected(patient.getSmokes());
        boolean showDialog;
        do {
            showDialog = false;
            var result = dialog.showAndWait();
            if (result.isPresent() && result.get().getButtonData() == ButtonData.OK_DONE) {
                try {
                    var name = new Name(controllerName.getText());
                    var idNumber = new IdNumber(controllerIdNumber.getText());
                    SexKind sexKind;
                    if (controllerSexFem.isSelected()) {
                        sexKind = SexKind.FEM;
                    } else {
                        sexKind = SexKind.MASC;
                    }
                    var address = new Address(controllerAddress.getText());
                    var results = new Results();
                    results.setAll(controllerResults);
                    var items = table.getItems();
                    if (!patient.getName().getProperty().getValue().equals(name.getProperty().getValue())
                            && items.stream().anyMatch(
                                    p -> p.getName().getProperty().getValue().equals(name.getProperty().getValue()))) {
                        throw new IntegrityException(messages.getString("models.table.nameExistsError"));
                    }
                    if (!patient.getIdNumber().getProperty().getValue().equals(idNumber.getProperty().getValue())
                            && items.stream().anyMatch(p -> p.getIdNumber().getProperty().getValue()
                                    .equals(idNumber.getProperty().getValue()))) {
                        throw new IntegrityException(messages.getString("models.table.idNumberExistsError"));
                    }
                    patient.setName(name);
                    patient.setIdNumber(idNumber);
                    patient.getSex().setKind(sexKind);
                    patient.setAddress(address);
                    patient.setResults(results);
                    patient.setIsInProgram(controllerIsInProgram.isSelected());
                    patient.setSmokes(controllerSmokes.isSelected());
                } catch (IntegrityException e) {
                    var alert = new Alert(AlertType.ERROR);
                    alert.setTitle(messages.getString("ui.dialogEditAdultPatient.error.title"));
                    alert.setHeaderText(messages.getString("ui.dialogEditAdultPatient.error.header"));
                    alert.setContentText(e.getMessage());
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
        var controllerName = controller.getName();
        var controllerIdNumber = controller.getIdNumber();
        var controllerSexFem = controller.getSexFem();
        var controllerSexMasc = controller.getSexMasc();
        var controllerAddress = controller.getAddress();
        var controllerResults = controller.getResults().getItems();
        var controllerLivesAlone = controller.getLivesAlone();
        var controllerMainDisease = controller.getMainDisease();
        controllerName.setText(patient.getName().getProperty().getValue());
        controllerIdNumber.setText(patient.getIdNumber().getProperty().getValue());
        if (patient.getSex().getKind() == SexKind.FEM) {
            controllerSexFem.setSelected(true);
        } else {
            controllerSexMasc.setSelected(true);
        }
        controllerAddress.setText(patient.getAddress().getProperty().getValue());
        controllerResults.addAll(patient.getResults().getList());
        controllerLivesAlone.setSelected(patient.getLivesAlone());
        var key = switch (patient.getChronicDisease()) {
            case ChronicDisease.NONE -> "ui.dialog.diseases.none";
            case ChronicDisease.HYPERTENSION -> "ui.dialog.diseases.hypertension";
            case ChronicDisease.DIABETES -> "ui.dialog.diseases.diabetes";
            case ChronicDisease.ASTHMA -> "ui.dialog.diseases.asthma";
            case ChronicDisease.HEART_DISEASE -> "ui.dialog.diseases.heart";
            default -> "ui.dialog.diseases.other";
        };
        controllerMainDisease.setValue(messages.getString(key));
        boolean showDialog;
        do {
            showDialog = false;
            var result = dialog.showAndWait();
            if (result.isPresent() && result.get().getButtonData() == ButtonData.OK_DONE) {
                try {
                    var name = new Name(controllerName.getText());
                    var idNumber = new IdNumber(controllerIdNumber.getText());
                    SexKind sexKind;
                    if (controllerSexFem.isSelected()) {
                        sexKind = SexKind.FEM;
                    } else {
                        sexKind = SexKind.MASC;
                    }
                    var address = new Address(controllerAddress.getText());
                    var results = new Results();
                    results.setAll(controllerResults);
                    ChronicDisease chronicDisease;
                    var mainDisease = controllerMainDisease.getValue();
                    if (mainDisease.equals(messages.getString("ui.dialog.diseases.none"))) {
                        chronicDisease = ChronicDisease.NONE;
                    } else if (mainDisease.equals(messages.getString("ui.dialog.diseases.hypertension"))) {
                        chronicDisease = ChronicDisease.HYPERTENSION;
                    } else if (mainDisease.equals(messages.getString("ui.dialog.diseases.diabetes"))) {
                        chronicDisease = ChronicDisease.DIABETES;
                    } else if (mainDisease.equals(messages.getString("ui.dialog.diseases.asthma"))) {
                        chronicDisease = ChronicDisease.ASTHMA;
                    } else if (mainDisease.equals(messages.getString("ui.dialog.diseases.heart"))) {
                        chronicDisease = ChronicDisease.HEART_DISEASE;
                    } else {
                        chronicDisease = ChronicDisease.OTHER;
                    }
                    var items = table.getItems();
                    if (!patient.getName().getProperty().getValue().equals(name.getProperty().getValue())
                            && items.stream().anyMatch(
                                    p -> p.getName().getProperty().getValue().equals(name.getProperty().getValue()))) {
                        throw new IntegrityException(messages.getString("models.table.nameExistsError"));
                    }
                    if (!patient.getIdNumber().getProperty().getValue().equals(idNumber.getProperty().getValue())
                            && items.stream().anyMatch(p -> p.getIdNumber().getProperty().getValue()
                                    .equals(idNumber.getProperty().getValue()))) {
                        throw new IntegrityException(messages.getString("models.table.idNumberExistsError"));
                    }
                    patient.setName(name);
                    patient.setIdNumber(idNumber);
                    patient.getSex().setKind(sexKind);
                    patient.setAddress(address);
                    patient.setResults(results);
                    patient.setLivesAlone(controllerLivesAlone.isSelected());
                    patient.setChronicDisease(chronicDisease);
                } catch (IntegrityException e) {
                    var alert = new Alert(AlertType.ERROR);
                    alert.setTitle(messages.getString("ui.dialogEditOldPatient.error.title"));
                    alert.setHeaderText(messages.getString("ui.dialogEditOldPatient.error.header"));
                    alert.setContentText(e.getMessage());
                    alert.showAndWait();
                    showDialog = true;
                }
            }
        } while (showDialog);
    }

}