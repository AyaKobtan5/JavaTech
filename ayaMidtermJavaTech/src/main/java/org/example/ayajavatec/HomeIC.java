package org.example.ayajavatec;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;

public class HomeIC {

    @FXML
    private GridPane grid;

    private int x = 0, y = 0;


    @FXML
    void initialize() {

    }

    public void addGrid(Parent s) {
        grid.getColumnConstraints().clear();
        grid.getRowConstraints().clear();


        grid.add(s, x, y);
        x++;
        if (x == 4) {
            x = 0;
            y++;
        }


    }

}
