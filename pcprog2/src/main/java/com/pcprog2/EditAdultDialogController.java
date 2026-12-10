package com.pcprog2;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;

public class EditAdultDialogController extends EditChildDialogController {

    @FXML
    private CheckBox isInProgram;
    @FXML
    private CheckBox smokes;

    public CheckBox getIsInProgram() {
        return isInProgram;
    }

    public CheckBox getSmokes() {
        return smokes;
    }

}