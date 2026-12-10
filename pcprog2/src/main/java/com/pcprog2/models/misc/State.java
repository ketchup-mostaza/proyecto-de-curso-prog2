package com.pcprog2.models.misc;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.pcprog2.models.Address;
import com.pcprog2.models.AdultPatient;
import com.pcprog2.models.ChildPatient;
import com.pcprog2.models.IdNumber;
import com.pcprog2.models.Name;
import com.pcprog2.models.OldPatient;
import com.pcprog2.models.Patient;
import com.pcprog2.models.Results;
import com.pcprog2.models.Sex;
import com.pcprog2.models.Sex.SexKind;

public class State implements Serializable {

    public abstract class PatientState {

        private String name;
        private String idNumber;
        private Sex.SexKind sexKind;
        private String address;
        private List<Integer> results;

        protected PatientState(Patient patient) {
            this.name = patient.getName().getProperty().getValue();
            this.idNumber = patient.getIdNumber().getProperty().getValue();
            this.sexKind = patient.getSex().getKind();
            this.address = patient.getAddress().getProperty().getValue();
            this.results = patient.getResults().getList();
        }

        public String getName() {
            return name;
        }

        public String getIdNumber() {
            return idNumber;
        }

        public SexKind getSexKind() {
            return sexKind;
        }

        public String getAddress() {
            return address;
        }

        public List<Integer> getResults() {
            return results;
        }

    }

    public class ChildPatientState extends PatientState implements Serializable {

        public ChildPatientState(ChildPatient patient) {
            super(patient);
        }

        public ChildPatient toChildPatient() throws IntegrityException {
            var name = new Name(getName());
            var idNumber = new IdNumber(getIdNumber());
            var sex = new Sex(getSexKind());
            var address = new Address(getAddress());
            var results = new Results();
            results.setAll(getResults());
            return new ChildPatient(name, idNumber, sex, address, results);
        }

    }

    public class AdultPatientState extends PatientState implements Serializable {

        public AdultPatientState(AdultPatient patient) {
            super(patient);
        }

        public AdultPatient toAdultPatient() throws IntegrityException {
            var name = new Name(getName());
            var idNumber = new IdNumber(getIdNumber());
            var sex = new Sex(getSexKind());
            var address = new Address(getAddress());
            var results = new Results();
            results.setAll(getResults());
            return new AdultPatient(name, idNumber, sex, address, results);
        }

    }

    public class OldPatientState extends PatientState implements Serializable {

        public OldPatientState(OldPatient patient) {
            super(patient);
        }

        public OldPatient toOldPatient() throws IntegrityException {
            var name = new Name(getName());
            var idNumber = new IdNumber(getIdNumber());
            var sex = new Sex(getSexKind());
            var address = new Address(getAddress());
            var results = new Results();
            results.setAll(getResults());
            return new OldPatient(name, idNumber, sex, address, results);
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
            list.add(patient);
        }
        return list;
    }

}