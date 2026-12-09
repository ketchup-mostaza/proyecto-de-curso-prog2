package com.pcprog2;

import javafx.fxml.FXML;
import javafx.scene.control.Spinner;

public class AddResultDialogController {

    @FXML
    private Spinner<Integer> result;

    public Spinner<Integer> getResult() {
        return result;
    }

}