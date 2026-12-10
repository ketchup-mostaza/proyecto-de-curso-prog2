package com.pcprog2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

public class VaxxedChildrenDialogController {

    @FXML
    private Label header;
    @FXML
    private ListView<String> patients;

    public Label getHeader() {
        return header;
    }

    public ListView<String> getPatients() {
        return patients;
    }

}