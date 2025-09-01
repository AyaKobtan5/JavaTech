package org.example.ayajavatec;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import org.example.ayajavatec.Objects.Product;
import static org.example.ayajavatec.DB.updateProduct;


public class ItemDetail {

    @FXML
    private Text description;

    @FXML
    private ImageView image;

    @FXML
    private Spinner<Integer> quantity;

    @FXML
    private Label quantityL;
    @FXML
    private Label errorL;

    WidgetC widgetC;
    Product product;

    @FXML
    void initialize() {
        System.out.println(product);

        quantity.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1));

    }


    public void setItem(Product product) {
        System.out.println(product);
        if (product.getProductDescription() == null) {
            description.setText("No description");
        } else {
            description.setText(product.getProductDescription());
        }
        image.setImage(new Image(product.getProductImage()));
        quantityL.setText(Integer.toString(product.getProductQuantity()));
    }

    public void setUp(Product product, WidgetC widgetC) {
        System.out.println(product);
        this.product = product;
        this.widgetC = widgetC;
        setItem(product);
    }

    @FXML
    public void onBackClick() {
        widgetC.getBack();
    }


    @FXML
    public void onPurchaseClick() {
        int q = quantity.getValue();
        int inStock = product.getProductQuantity();

        if (q > inStock) {
            errorL.setText("Not enough in stock");
        } else {
            product.setProductQuantity(inStock - q);
            errorL.setText("Purchase successful");
            inStock -= q;
            quantityL.setText(Integer.toString(inStock));
            product.setProductQuantity(inStock);
            // update product in database
            updateProduct(product);
        }
    }


}
