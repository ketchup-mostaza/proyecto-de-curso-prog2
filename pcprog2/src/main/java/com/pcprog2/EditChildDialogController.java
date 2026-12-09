package com.pcprog2;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class EditChildDialogController {

    @FXML
    private TextField name;
    @FXML
    private TextField idNumber;

    public TextField getName() {
        return name;
    }

    public TextField getIdNumber() {
        return idNumber;
    }

}
