package org.example.ayajavatec;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.example.ayajavatec.HomeC;
import org.example.ayajavatec.ItemDetail;
import org.example.ayajavatec.Objects.Product;

import java.io.IOException;

public class WidgetC {

    @FXML
    private ImageView image;

    @FXML
    private Label priceL;

    @FXML
    private Label titleL;

    Product product;
    Scene scene;
    HomeC homeController;

    public void setWidget(Product product) {
        this.product = product;
        System.out.println(product);
        titleL.setText(product.getProductName());
        priceL.setText("$" + product.getProductPrice());
        image.setImage(new Image(product.getProductImage()));

    }

    public void setHomeScene(Scene scene, HomeC homeController) {
        this.scene = scene;
        this.homeController = homeController;
    }

    public void onWidgetClick() throws IOException {
        System.out.println(product);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ItemDetail.fxml"));
        Node itemDetailParent = loader.load();
        ItemDetail itemDetail = loader.getController();
        itemDetail.setUp(this.product, this);

        homeController.getGridPane().setCenter(itemDetailParent);
    }

    public void getBack() {
        String category = product.getProductCategory();
        String Destination = "";

        switch (category) {
            case "Home Appliances":
                Destination = "ha";
                break;
            case "Computer":
                Destination = "cpbL";
                break;
            case "Room":
                Destination = "rmL";
                break;
            case "Sound":
                Destination = "sdL";
                break;
            case "Accessories":
                Destination = "accL";
                break;
        }
        try {
            homeController.goTo(Destination);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

