package com.pcprog2.models;

import com.pcprog2.models.misc.IntegrityException;

public class AdultPatient extends Patient {

    public AdultPatient(String name, String idNumber) throws IntegrityException {
        super(name, idNumber);
    }

}