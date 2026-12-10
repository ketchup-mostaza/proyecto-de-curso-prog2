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

    public void setName(Name name) throws IntegrityException {
        this.name.setValue(name.getProperty().getValue());
    }

    public IdNumber getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(IdNumber idNumber) throws IntegrityException {
        this.idNumber.setValue(idNumber.getProperty().getValue());
    }

    public Sex getSex() {
        return sex;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) throws IntegrityException {
        this.address.setValue(address.getProperty().getValue());
    }

    public Results getResults() {
        return results;
    }

    public void setResults(Results results) {
        this.results.setAll(results);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Patient
                && idNumber.getProperty().getValue().equals(((Patient) o).getIdNumber().getProperty().getValue());
    }

}