package com.pcprog2.models;

import com.pcprog2.models.misc.IntegrityException;

public class ChildPatient extends Patient {

    public ChildPatient(String name, String idNumber) throws IntegrityException {
        super(name, idNumber);
    }

}