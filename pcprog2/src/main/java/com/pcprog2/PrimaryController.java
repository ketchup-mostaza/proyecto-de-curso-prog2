package com.pcprog2;

import javafx.application.Platform;
import javafx.fxml.FXML;

public class PrimaryController {

    @FXML
    private void exitApp() {
        Platform.exit();
    }

}