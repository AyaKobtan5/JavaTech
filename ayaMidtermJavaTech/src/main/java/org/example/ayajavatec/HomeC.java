package org.example.ayajavatec;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.example.ayajavatec.Objects.Product;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import static org.example.ayajavatec.DB.getItems;


public class HomeC {

    @FXML
    private Hyperlink accL;

    @FXML
    private Hyperlink cpbL;

    @FXML
    private Hyperlink haL;

    @FXML
    private BorderPane mainBorder;

    @FXML
    private Hyperlink rmL;

    @FXML
    private ScrollPane scrollPane;

    @FXML
    private Hyperlink sdL;

    @FXML
    private Label username;



    @FXML
    void initialize() throws IOException {
        username.setText(UserData.name + " " + UserData.lName);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("HomepageCatalog.fxml"));
        scrollPane.setContent(loader.load());
        HomeCC cont = loader.getController();
        cont.setHomeController(this);

        ;
    }


    @FXML
    private void onLabelClick(ActionEvent event) throws IOException {
        Hyperlink link = (Hyperlink) event.getSource();
        goTo(link.getId());
    }

    private void loadCatalog(ArrayList<Product> products) throws IOException {
        FXMLLoader itemsLoader = new FXMLLoader(getClass().getResource("HomePageItems.fxml"));
        Parent itemsParent = itemsLoader.load();
        HomeIC homeIController = itemsLoader.getController();
        for (Product product : products) {
            FXMLLoader widgetLoader = new FXMLLoader(getClass().getResource("Widget.fxml"));
            Parent widgetParent = widgetLoader.load();
            WidgetC widgetController = widgetLoader.getController();
            widgetController.setHomeScene(mainBorder.getScene(), this);
            widgetController.setWidget(product);
            homeIController.addGrid(widgetParent);
        }
        mainBorder.setCenter(itemsParent);
    }

    public void goTo(String link) throws IOException {
        ArrayList<Product> products;

        // Get items based on the category and returns THEM IN an ArrayList
        switch (link) {
            case "haL":
                products = getItems("Home Appliance");
                loadCatalog(products);
                break;
            case "cpbL":
                products = getItems("Computer");
                loadCatalog(products);
                break;
            case "rmL":
                products = getItems("Room");
                loadCatalog(products);
                break;
            case "sdL":
                products = getItems("Sound");
                loadCatalog(products);
                break;
            case "accL":
                products = getItems("Accessories");
                loadCatalog(products);
                break;
        }
    }



    public BorderPane getGridPane() {
        return mainBorder;
    }
    public ScrollPane getScrollPane() {
        return scrollPane;
    }

    @FXML
    public void onLogout(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Login.fxml"));
        Scene scene = new Scene(loader.load(), 766, 403);
        Stage stage = (Stage) mainBorder.getScene().getWindow();
        Stage newStage = new Stage();
        newStage.setScene(scene);
        newStage.setResizable(false);
        newStage.setTitle("Login");
        newStage.show();
        stage.close();
    }
}
