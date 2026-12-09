package com.pcprog2.models;

import com.pcprog2.models.misc.IntegrityException;

public class ChildPatient extends Patient {

    public ChildPatient(Name name, IdNumber idNumber) throws IntegrityException {
        super(name, idNumber);
    }

}