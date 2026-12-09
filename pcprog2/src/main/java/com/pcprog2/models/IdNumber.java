package com.pcprog2.models;

import com.pcprog2.App;
import com.pcprog2.models.misc.IntegrityException;

import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleStringProperty;

public class IdNumber {

    private SimpleStringProperty property;

    public IdNumber(String idNumber) throws IntegrityException {
        property = new SimpleStringProperty();
        setValue(idNumber);
    }

    public ReadOnlyStringProperty getProperty() {
        return property;
    }

    public void setValue(String idNumber) throws IntegrityException {
        if (idNumber.length() == 0) {
            throw new IntegrityException(App.getMessages().getString("models.patient.invalidIdNumberError"));
        }
        property.setValue(idNumber);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof IdNumber && property.getValue().equals(((IdNumber) o).getProperty().getValue());
    }

}