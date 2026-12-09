package com.pcprog2.models;

import com.pcprog2.App;
import com.pcprog2.models.misc.IntegrityException;

import javafx.beans.property.SimpleStringProperty;

public abstract class Patient {

    private SimpleStringProperty nameProperty;
    private SimpleStringProperty idNumberProperty;

    protected Patient(String name, String idNumber) throws IntegrityException {
        validateName(name);
        validateIdNumber(idNumber);
        nameProperty = new SimpleStringProperty(name);
        idNumberProperty = new SimpleStringProperty(idNumber);
    }

    private void validateName(String name) throws IntegrityException {
        if (name.length() == 0) {
            throw new IntegrityException(App.getMessages().getString("models.patient.invalidNameError"));
        }
    }

    public SimpleStringProperty getNameProperty() {
        return nameProperty;
    }

    public void setNameProperty(String name) throws IntegrityException {
        validateName(name);
        nameProperty.setValue(name);
    }

    private void validateIdNumber(String idNumber) throws IntegrityException {
        if (idNumber.length() == 0) {
            throw new IntegrityException(App.getMessages().getString("models.patient.invalidIdNumberError"));
        }
    }

    public SimpleStringProperty getIdNumberProperty() {
        return idNumberProperty;
    }

    public void setIdNumberProperty(String idNumber) throws IntegrityException {
        validateIdNumber(idNumber);
        idNumberProperty.setValue(idNumber);
    }

}