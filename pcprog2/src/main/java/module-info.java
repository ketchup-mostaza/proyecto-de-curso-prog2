module com.pcprog2 {
    requires transitive javafx.controls;
    requires javafx.fxml;

    opens com.pcprog2 to javafx.fxml;

    exports com.pcprog2;
}