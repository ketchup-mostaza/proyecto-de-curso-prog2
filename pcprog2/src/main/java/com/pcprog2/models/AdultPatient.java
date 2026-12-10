package com.pcprog2.models;

import com.pcprog2.models.misc.IntegrityException;

public class AdultPatient extends Patient {

    private boolean isInProgram;
    private boolean smokes;

    public AdultPatient(Name name, IdNumber idNumber, Sex sex, Address address, Results results, boolean isInProgram,
            boolean smokes)
            throws IntegrityException {
        super(name, idNumber, sex, address, results);
        setIsInProgram(isInProgram);
        setSmokes(smokes);
    }

    public boolean getIsInProgram() {
        return isInProgram;
    }

    public void setIsInProgram(boolean isInProgram) {
        this.isInProgram = isInProgram;
    }

    public boolean getSmokes() {
        return smokes;
    }

    public void setSmokes(boolean smokes) {
        this.smokes = smokes;
    }

}