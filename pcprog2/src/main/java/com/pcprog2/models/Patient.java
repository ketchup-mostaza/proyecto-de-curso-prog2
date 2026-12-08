package com.pcprog2.models;

import com.pcprog2.App;
import com.pcprog2.models.misc.IntegrityException;

import javafx.beans.property.SimpleStringProperty;

public abstract class Patient {

    private SimpleStringProperty nameProperty;
    private SimpleStringProperty idNumberProperty;

    protected Patient(String name, String idNumber) throws IntegrityException {
        if (name.length() == 0) {
            throw new IntegrityException(App.getMessages().getString("models.patient.invalidNameError"));
        }
        if (idNumber.length() == 0) {
            throw new IntegrityException(App.getMessages().getString("models.patient.invalidIdNumberError"));
        }

        nameProperty = new SimpleStringProperty(name);
        idNumberProperty = new SimpleStringProperty(idNumber);
    }

    public SimpleStringProperty getNameProperty() {
        return nameProperty;
    }

    public SimpleStringProperty getIdNumberProperty() {
        return idNumberProperty;
    }

}