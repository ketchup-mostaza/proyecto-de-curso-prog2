package com.pcprog2;

import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;

public class EditChildDialogController {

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

}