package com.pcprog2.models;

import com.pcprog2.models.misc.IntegrityException;

public class ClinicNumber {

    private int value;

    public ClinicNumber(int value) throws IntegrityException {
        setValue(value);
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) throws IntegrityException {
        if (value < 0) {
            throw new IntegrityException("models.patient.child.invalidClinicNumberError");
        }
        this.value = value;
    }

}