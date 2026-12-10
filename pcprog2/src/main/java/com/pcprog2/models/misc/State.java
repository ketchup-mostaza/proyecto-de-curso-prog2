package com.pcprog2.models.misc;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.pcprog2.App;
import com.pcprog2.models.Address;
import com.pcprog2.models.AdultPatient;
import com.pcprog2.models.ChildPatient;
import com.pcprog2.models.ChronicDisease;
import com.pcprog2.models.ClinicNumber;
import com.pcprog2.models.IdNumber;
import com.pcprog2.models.Name;
import com.pcprog2.models.OldPatient;
import com.pcprog2.models.Patient;
import com.pcprog2.models.Results;
import com.pcprog2.models.Sex;
import com.pcprog2.models.Sex.SexKind;

public class State implements Serializable {

    public abstract class PatientState implements Serializable {

        private String name;
        private String idNumber;
        private SexKind sexKind;
        private String address;
        private List<Integer> results;

        protected PatientState(String name, String idNumber, SexKind sexKind, String address, List<Integer> results) {
            setName(name);
            setIdNumber(idNumber);
            setSexKind(sexKind);
            setAddress(address);
            setResults(results);
        }

        protected PatientState(Patient patient) {
            this(patient.getName().getProperty().getValue(), patient.getIdNumber().getProperty().getValue(),
                    patient.getSex().getKind(), patient.getAddress().getProperty().getValue(),
                    List.copyOf(patient.getResults().getList()));
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getIdNumber() {
            return idNumber;
        }

        public void setIdNumber(String idNumber) {
            this.idNumber = idNumber;
        }

        public SexKind getSexKind() {
            return sexKind;
        }

        public void setSexKind(SexKind sexKind) {
            this.sexKind = sexKind;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public List<Integer> getResults() {
            return results;
        }

        public void setResults(List<Integer> results) {
            this.results = results;
        }

    }

    public class ChildPatientState extends PatientState {

        private int clinicNumber;
        private boolean isVaxxed;

        public ChildPatientState(String name, String idNumber, SexKind sexKind, String address, List<Integer> results,
                int clinicNumber, boolean isVaxxed) {
            super(name, idNumber, sexKind, address, results);
            setClinicNumber(clinicNumber);
            setIsVaxxed(isVaxxed);
        }

        public ChildPatientState(ChildPatient patient) {
            super(patient);
            setClinicNumber(patient.getClinicNumber().getValue());
            setIsVaxxed(patient.getIsVaxxed());
        }

        public int getClinicNumber() {
            return clinicNumber;
        }

        public void setClinicNumber(int clinicNumber) {
            this.clinicNumber = clinicNumber;
        }

        public boolean getIsVaxxed() {
            return isVaxxed;
        }

        public void setIsVaxxed(boolean isVaxxed) {
            this.isVaxxed = isVaxxed;
        }

        public ChildPatient toChildPatient() throws IntegrityException {
            var name = new Name(getName());
            var idNumber = new IdNumber(getIdNumber());
            var sex = new Sex(getSexKind());
            var address = new Address(getAddress());
            var results = new Results();
            results.setAll(getResults());
            var clinicNumber = new ClinicNumber(this.clinicNumber);
            return new ChildPatient(name, idNumber, sex, address, results, clinicNumber, isVaxxed);
        }

    }

    public class AdultPatientState extends PatientState {

        private boolean isInProgram;
        private boolean smokes;

        public AdultPatientState(String name, String idNumber, SexKind sexKind, String address, List<Integer> results,
                boolean isInProgram, boolean smokes) {
            super(name, idNumber, sexKind, address, results);
            setIsInProgram(isInProgram);
            setSmokes(smokes);
        }

        public AdultPatientState(AdultPatient patient) {
            super(patient);
            setIsInProgram(patient.getIsInProgram());
            setSmokes(patient.getSmokes());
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

        public AdultPatient toAdultPatient() throws IntegrityException {
            var name = new Name(getName());
            var idNumber = new IdNumber(getIdNumber());
            var sex = new Sex(getSexKind());
            var address = new Address(getAddress());
            var results = new Results();
            results.setAll(getResults());
            return new AdultPatient(name, idNumber, sex, address, results, isInProgram, smokes);
        }

    }

    public class OldPatientState extends PatientState {

        private boolean livesAlone;
        private ChronicDisease chronicDisease;

        public OldPatientState(String name, String idNumber, SexKind sexKind, String address, List<Integer> results,
                boolean livesAlone, ChronicDisease chronicDisease) {
            super(name, idNumber, sexKind, address, results);
            setLivesAlone(livesAlone);
            setChronicDisease(chronicDisease);
        }

        public OldPatientState(OldPatient patient) {
            super(patient);
            setLivesAlone(patient.getLivesAlone());
            setChronicDisease(patient.getChronicDisease());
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

        public OldPatient toOldPatient() throws IntegrityException {
            var name = new Name(getName());
            var idNumber = new IdNumber(getIdNumber());
            var sex = new Sex(getSexKind());
            var address = new Address(getAddress());
            var results = new Results();
            results.setAll(getResults());
            return new OldPatient(name, idNumber, sex, address, results, livesAlone, chronicDisease);
        }

    }

    private List<PatientState> patients;

    public State(List<Patient> patients) {
        this.patients = patients.stream().map(p -> {
            PatientState state;
            if (p instanceof ChildPatient) {
                state = new ChildPatientState((ChildPatient) p);
            } else if (p instanceof AdultPatient) {
                state = new AdultPatientState((AdultPatient) p);
            } else {
                state = new OldPatientState((OldPatient) p);
            }
            return state;
        }).toList();
    }

    public List<Patient> toPatientsList() throws IntegrityException {
        var list = new ArrayList<Patient>();
        for (PatientState s : patients) {
            Patient patient;
            if (s instanceof ChildPatientState) {
                patient = ((ChildPatientState) s).toChildPatient();
            } else if (s instanceof AdultPatientState) {
                patient = ((AdultPatientState) s).toAdultPatient();
            } else { // s instanceof OldPatientState
                patient = ((OldPatientState) s).toOldPatient();
            }
            if (list.stream().anyMatch(
                    p -> p.getName().getProperty().getValue().equals(patient.getName().getProperty().getValue()))) {
                throw new IntegrityException(App.getMessages().getString("models.table.nameExistsError"));
            }
            if (list.stream().anyMatch(p -> p.getIdNumber().getProperty().getValue()
                    .equals(patient.getIdNumber().getProperty().getValue()))) {
                throw new IntegrityException(App.getMessages().getString("models.table.idNumberExistsError"));
            }
            list.add(patient);
        }
        return list;
    }

}