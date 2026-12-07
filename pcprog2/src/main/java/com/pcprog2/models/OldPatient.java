package com.pcprog2.models;

import com.pcprog2.models.misc.IntegrityException;

public class OldPatient extends Patient {

    public OldPatient(String name, String idNumber) throws IntegrityException {
        super(name, idNumber);
    }

}