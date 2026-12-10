package com.pcprog2;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Locale;
import java.util.ResourceBundle;

import com.pcprog2.models.Patient;

public class App extends Application {

    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;

    private static Stage stage;
    private static ResourceBundle messages;
    private static Scene scene;
    private static ObservableList<Patient> patients;

    public static ResourceBundle getMessages() {
        return messages;
    }

    public static Scene getScene() {
        return scene;
    }

    public static ObservableList<Patient> getPatients() {
        return patients;
    }

    @Override
    public void start(Stage stage) throws IOException {
        App.stage = stage;
        Locale.setDefault(Locale.ENGLISH);
        patients = FXCollections.observableArrayList();
        messages = ResourceBundle.getBundle("com.pcprog2.i18n.messages", Locale.forLanguageTag("es"));
        stage.setTitle(messages.getString("app.title"));
        scene = new Scene(loadFXML("primary"), DEFAULT_WIDTH, DEFAULT_HEIGHT);
        stage.setScene(scene);
        stage.setMinWidth(DEFAULT_WIDTH);
        stage.setMinHeight(DEFAULT_HEIGHT);
        stage.show();
    }

    private static Parent loadFXML(String fxml) throws IOException {
        var fxmlLoader = new FXMLLoader(App.class.getResource("fxml/" + fxml + ".fxml"), messages);
        return fxmlLoader.load();
    }

    public static void setRoot(Locale locale) throws IOException {
        messages = ResourceBundle.getBundle("com.pcprog2.i18n.messages", locale);
        stage.setTitle(messages.getString("app.title"));
        var fxmlLoader = new FXMLLoader(App.class.getResource("fxml/primary.fxml"), messages);
        scene.setRoot(fxmlLoader.load());
        PrimaryController controller = fxmlLoader.getController();
        if (locale.equals(Locale.ENGLISH)) {
            controller.getLanguageEnglish().setSelected(true);
        } else {
            controller.getLanguageSpanish().setSelected(true);
        }
    }

    public static void main(String[] args) {
        launch();
    }

}