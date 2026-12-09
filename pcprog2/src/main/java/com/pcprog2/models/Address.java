package com.pcprog2.models;

import com.pcprog2.App;
import com.pcprog2.models.misc.IntegrityException;

import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleStringProperty;

public class Address {

    private SimpleStringProperty property;

    public Address(String address) throws IntegrityException {
        property = new SimpleStringProperty();
        setValue(address);
    }

    public ReadOnlyStringProperty getProperty() {
        return property;
    }

    public void setValue(String address) throws IntegrityException {
        if (address.length() == 0) {
            throw new IntegrityException(App.getMessages().getString("models.patient.invalidAddressError"));
        }
        property.setValue(address);
    }

}