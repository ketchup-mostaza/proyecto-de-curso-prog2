package com.pcprog2.models;

import com.pcprog2.models.misc.IntegrityException;

public class ChildPatient extends Patient {

    public ChildPatient(Name name, IdNumber idNumber, Sex sex) throws IntegrityException {
        super(name, idNumber, sex);
    }

}