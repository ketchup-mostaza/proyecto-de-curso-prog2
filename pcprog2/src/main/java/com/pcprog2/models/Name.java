package com.pcprog2.models;

import com.pcprog2.App;
import com.pcprog2.models.misc.IntegrityException;

import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleStringProperty;

public class Name {

    private SimpleStringProperty property;

    public Name(String name) throws IntegrityException {
        property = new SimpleStringProperty();
        setValue(name);
    }

    public ReadOnlyStringProperty getProperty() {
        return property;
    }

    public void setValue(String name) throws IntegrityException {
        if (name.length() == 0) {
            throw new IntegrityException(App.getMessages().getString("models.patient.invalidNameError"));
        }
        property.setValue(name);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Name && property.getValue().equals(((Name) o).getProperty().getValue());
    }

}