module com.pcprog2 {
    requires transitive javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;

    opens com.pcprog2 to javafx.fxml;

    exports com.pcprog2;
    exports com.pcprog2.models;
}