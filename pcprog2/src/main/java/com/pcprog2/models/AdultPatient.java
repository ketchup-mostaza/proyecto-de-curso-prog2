package com.pcprog2.models;

import com.pcprog2.models.misc.IntegrityException;

public class AdultPatient extends Patient {

    public AdultPatient(Name name, IdNumber idNumber, Sex sex) throws IntegrityException {
        super(name, idNumber, sex);
    }

}