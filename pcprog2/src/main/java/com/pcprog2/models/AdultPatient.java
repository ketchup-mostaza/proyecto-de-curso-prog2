package com.pcprog2.models;

import com.pcprog2.models.misc.IntegrityException;

public class AdultPatient extends Patient {

    public AdultPatient(Name name, IdNumber idNumber) throws IntegrityException {
        super(name, idNumber);
    }

}