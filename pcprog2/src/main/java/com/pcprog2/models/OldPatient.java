package com.pcprog2.models;

import com.pcprog2.models.misc.IntegrityException;

public class OldPatient extends Patient {

    private boolean livesAlone;
    private ChronicDisease chronicDisease;

    public OldPatient(Name name, IdNumber idNumber, Sex sex, Address address, Results results, boolean livesAlone,
            ChronicDisease chronicDisease) throws IntegrityException {
        super(name, idNumber, sex, address, results);
        setLivesAlone(livesAlone);
        setChronicDisease(chronicDisease);
    }

    public boolean getLivesAlone() {
        return livesAlone;
    }

    public void setLivesAlone(boolean livesAlone) {
        this.livesAlone = livesAlone;
    }

    public ChronicDisease getChronicDisease() {
        return chronicDisease;
    }

    public void setChronicDisease(ChronicDisease chronicDisease) {
        this.chronicDisease = chronicDisease;
    }

}