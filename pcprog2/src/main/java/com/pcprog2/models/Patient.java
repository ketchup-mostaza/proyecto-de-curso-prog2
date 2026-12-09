package com.pcprog2.models;

import com.pcprog2.models.misc.IntegrityException;

public abstract class Patient {

    private Name name;
    private IdNumber idNumber;

    protected Patient(Name name, IdNumber idNumber) throws IntegrityException {
        setName(name);
        setIdNumber(idNumber);
    }

    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public IdNumber getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(IdNumber idNumber) {
        this.idNumber = idNumber;
    }

}