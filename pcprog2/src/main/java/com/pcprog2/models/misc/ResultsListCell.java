package com.pcprog2.models.misc;

import javafx.scene.control.ListCell;

public class ResultsListCell extends ListCell<Integer> {

    @Override
    public void updateItem(Integer item, boolean empty) {
        super.updateItem(item, empty);

        setText(empty ? null : item.toString());
    }

}