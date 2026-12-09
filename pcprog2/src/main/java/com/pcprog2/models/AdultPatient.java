package com.pcprog2.models;

import com.pcprog2.models.misc.IntegrityException;

public class AdultPatient extends Patient {

    public AdultPatient(Name name, IdNumber idNumber, Sex sex, Address address, Results results)
            throws IntegrityException {
        super(name, idNumber, sex, address, results);
    }

}