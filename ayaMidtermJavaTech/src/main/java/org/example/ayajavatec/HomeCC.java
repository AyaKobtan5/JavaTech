package org.example.ayajavatec;

import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import org.example.ayajavatec.HomeC;

import java.io.IOException;

public class HomeCC {
    HomeC homeController;


    @FXML
    private void onClick(MouseEvent event) throws IOException {
        String id = event.getPickResult().getIntersectedNode().getId();
        if(id != null){
            homeController.goTo(id);
        }
    }

    public void setHomeController(HomeC homeController){
        this.homeController = homeController;
    }
}
