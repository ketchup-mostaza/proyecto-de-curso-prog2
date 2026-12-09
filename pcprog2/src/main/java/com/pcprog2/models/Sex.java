package com.pcprog2.models;

import com.pcprog2.App;

import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleStringProperty;

public class Sex {

    public enum SexKind {

        FEM,
        MASC,
        // INTERSEX,
        // It's ADVANCED biology.

    }

    private SexKind kind;
    private SimpleStringProperty property;

    public Sex(SexKind kind) {
        this.kind = kind;
        String messageKey = switch (kind) {
            case SexKind.FEM -> "ui.table.columnSex.fem";
            case SexKind.MASC -> "ui.table.columnSex.masc";
        };
        property = new SimpleStringProperty(App.getMessages().getString(messageKey));
    }

    public SexKind getKind() {
        return kind;
    }

    public void setKind(SexKind kind) {
        this.kind = kind;
        String messageKey = switch (kind) {
            case SexKind.FEM -> "ui.table.columnSex.fem";
            case SexKind.MASC -> "ui.table.columnSex.masc";
        };
        property.setValue(App.getMessages().getString(messageKey));
    }

    public ReadOnlyStringProperty getProperty() {
        return property;
    }

}