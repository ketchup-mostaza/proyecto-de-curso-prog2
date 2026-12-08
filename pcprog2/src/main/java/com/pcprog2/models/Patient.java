package com.pcprog2.models;

import com.pcprog2.App;
import com.pcprog2.models.misc.IntegrityException;

public abstract class Patient {

    private String name;
    private String idNumber;

    protected Patient(String name, String idNumber) throws IntegrityException {
        if (name.length() == 0) {
            throw new IntegrityException(App.getMessages().getString("models.patient.invalidNameError"));
        }
        if (idNumber.length() == 0) {
            throw new IntegrityException(App.getMessages().getString("models.patient.invalidIdNumberError"));
        }

        this.name = name;
        this.idNumber = idNumber;
    }

    public String getName() {
        return name;
    }

    public String getIdNumber() {
        return idNumber;
    }

}