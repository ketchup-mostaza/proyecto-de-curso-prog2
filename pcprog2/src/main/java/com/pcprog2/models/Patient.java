package com.pcprog2.models;

import com.pcprog2.models.misc.IntegrityException;

public abstract class Patient {

    private Name name;
    private IdNumber idNumber;
    private Sex sex;

    protected Patient(Name name, IdNumber idNumber, Sex sex) throws IntegrityException {
        setName(name);
        setIdNumber(idNumber);
        setSex(sex);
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

    public Sex getSex() {
        return sex;
    }

    public void setSex(Sex sex) {
        this.sex = sex;
    }

}