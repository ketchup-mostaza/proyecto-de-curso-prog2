package com.pcprog2;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;

public class EditChildDialogController extends EditDialogController {

    @FXML
    private TextField clinicNumber;
    @FXML
    private CheckBox isVaxxed;

    public TextField getClinicNumber() {
        return clinicNumber;
    }

    public CheckBox getIsVaxxed() {
        return isVaxxed;
    }

}