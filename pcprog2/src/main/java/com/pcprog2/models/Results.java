package com.pcprog2.models;

import java.util.Collection;

import com.pcprog2.App;
import com.pcprog2.models.misc.IntegrityException;

import javafx.beans.property.ReadOnlyListWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Results {

    private ObservableList<Integer> list;

    public Results() {
        list = FXCollections.observableArrayList();
    }

    public ReadOnlyListWrapper<Integer> getList() {
        return new ReadOnlyListWrapper<>(list);
    }

    public double getAverage() {
        return list.stream().reduce((a, b) -> a + b).map(i -> i / list.size()).orElse(0);
    }

    public void setAll(Results results) {
        list.setAll(results.getList());
    }

    public void setAll(Collection<? extends Integer> c) throws IntegrityException {
        if (c.stream().anyMatch(e -> e < 0 || e > 100)) {
            throw new IntegrityException(App.getMessages().getString("models.patients.invalidResultManyError"));
        }
        list.setAll(c);
    }

    public void addAll(Collection<? extends Integer> c) throws IntegrityException {
        if (c.stream().anyMatch(e -> e < 0 || e > 100)) {
            throw new IntegrityException(App.getMessages().getString("models.patients.invalidResultManyError"));
        }
        list.addAll(c);
    }

    public void remove(int index) {
        list.remove(index);
    }

}