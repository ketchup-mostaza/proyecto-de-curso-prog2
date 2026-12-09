package com.pcprog2.models;

import com.pcprog2.models.misc.IntegrityException;

public class OldPatient extends Patient {

    public OldPatient(Name name, IdNumber idNumber, Sex sex, Address address, Results results)
            throws IntegrityException {
        super(name, idNumber, sex, address, results);
    }

}