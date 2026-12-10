package com.pcprog2.models;

import com.pcprog2.App;
import com.pcprog2.models.misc.IntegrityException;

public class ChildPatient extends Patient {

    private int clinicNumber;
    private boolean isVaxxed;

    public ChildPatient(Name name, IdNumber idNumber, Sex sex, Address address, Results results, int clinicNumber,
            boolean isVaxxed)
            throws IntegrityException {
        super(name, idNumber, sex, address, results);
        setClinicNumber(clinicNumber);
        setIsVaxxed(isVaxxed);
    }

    public int getClinicNumber() {
        return clinicNumber;
    }

    public void setClinicNumber(int clinicNumber) throws IntegrityException {
        if (clinicNumber < 0) {
            throw new IntegrityException(App.getMessages().getString("models.patient.child.invalidClinicNumberError"));
        }
        this.clinicNumber = clinicNumber;
    }

    public boolean getIsVaxxed() {
        return isVaxxed;
    }

    public void setIsVaxxed(boolean isVaxxed) {
        this.isVaxxed = isVaxxed;
    }

}