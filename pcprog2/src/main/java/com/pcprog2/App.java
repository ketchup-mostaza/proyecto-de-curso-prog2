package com.pcprog2;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Locale;
import java.util.ResourceBundle;

import com.pcprog2.models.Patient;

public class App extends Application {

    private static ResourceBundle messages;
    private static Scene scene;

    @FXML
    private static TableView<Patient> table;

    public static String getMessage(String key) {
        return messages.getString(key);
    }

    @Override
    public void start(Stage stage) throws IOException {
        Locale.setDefault(Locale.ENGLISH);
        messages = ResourceBundle.getBundle("com.pcprog2.i18n.messages");
        scene = new Scene(loadFXML("primary"), 640, 480);
        stage.setScene(scene);
        stage.setMinWidth(640);
        stage.setMinHeight(480);
        stage.show();
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("fxml/" + fxml + ".fxml"), messages);
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}