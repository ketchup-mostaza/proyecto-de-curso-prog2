package com.pcprog2.models;

import java.time.LocalDate;
import java.time.Period;

import com.pcprog2.App;
import com.pcprog2.models.misc.IntegrityException;

import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleStringProperty;

public class IdNumber {

    private SimpleStringProperty property;

    public IdNumber(String idNumber) throws IntegrityException {
        property = new SimpleStringProperty();
        setValue(idNumber);
    }

    public ReadOnlyStringProperty getProperty() {
        return property;
    }

    public void setValue(String idNumber) throws IntegrityException {
        if (!validateIdNumber(idNumber)) {
            throw new IntegrityException(App.getMessages().getString("models.patient.invalidIdNumberError"));
        }
        property.setValue(idNumber);

    }

    private boolean validateIdNumber(String idNumber) {
        if (idNumber.length() != 11 || idNumber.chars().anyMatch(c -> !Character.isDigit(c))) {
            return false;
        }
        var now = LocalDate.now();
        var year = Integer.parseInt(idNumber.substring(0, 2));
        if (now.getYear() - year < 2000) {
            year += 1900;
        } else {
            year += 2000;
        }
        var month = Integer.parseInt(idNumber.substring(2, 4));
        if (month < 0 || month > 12) {
            return false;
        }
        var day = Integer.parseInt(idNumber.substring(4, 6));
        var expectedDays = switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            default -> month % 400 == 0 || month % 100 > 0 && month % 4 == 0 ? 29 : 28;
        };
        return day > 0 && day <= expectedDays;
    }

    public Period getAge() {
        var now = LocalDate.now();
        var value = property.getValue();
        var year = Integer.parseInt(value.substring(0, 2));
        if (now.getYear() - year < 2000) {
            year += 1900;
        } else {
            year += 2000;
        }
        var month = Integer.parseInt(value.substring(2, 4));
        var day = Integer.parseInt(value.substring(4, 6));
        var then = LocalDate.of(year, month, day);
        return Period.between(then, now);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof IdNumber && property.getValue().equals(((IdNumber) o).getProperty().getValue());
    }

}