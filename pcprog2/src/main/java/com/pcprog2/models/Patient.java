package com.pcprog2.models;

import com.pcprog2.models.misc.IntegrityException;

public abstract class Patient {

    private Name name;
    private IdNumber idNumber;
    private Sex sex;
    private Address address;
    private Results results;

    protected Patient(Name name, IdNumber idNumber, Sex sex, Address address, Results results)
            throws IntegrityException {
        this.name = name;
        this.idNumber = idNumber;
        this.sex = sex;
        this.address = address;
        this.results = results;
    }

    public Name getName() {
        return name;
    }

    public IdNumber getIdNumber() {
        return idNumber;
    }

    public Sex getSex() {
        return sex;
    }

    public Address getAddress() {
        return address;
    }

    public Results getResults() {
        return results;
    }

}