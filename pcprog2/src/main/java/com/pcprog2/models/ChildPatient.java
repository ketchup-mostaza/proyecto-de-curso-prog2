package com.pcprog2.models;

import com.pcprog2.models.misc.IntegrityException;

public class ChildPatient extends Patient {

    private ClinicNumber clinicNumber;
    private boolean isVaxxed;

    public ChildPatient(Name name, IdNumber idNumber, Sex sex, Address address, Results results,
            ClinicNumber clinicNumber, boolean isVaxxed) throws IntegrityException {
        super(name, idNumber, sex, address, results);
        this.clinicNumber = clinicNumber;
        setIsVaxxed(isVaxxed);
    }

    public ClinicNumber getClinicNumber() {
        return clinicNumber;
    }

    public void setClinicNumber(ClinicNumber clinicNumber) throws IntegrityException {
        this.clinicNumber.setValue(clinicNumber.getValue());
    }

    public boolean getIsVaxxed() {
        return isVaxxed;
    }

    public void setIsVaxxed(boolean isVaxxed) {
        this.isVaxxed = isVaxxed;
    }

}