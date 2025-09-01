package org.example.ayajavatec;

import com.csis231.api.service.CartService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.stage.Stage;
import org.example.ayajavatec.Objects.Product;

public class AddToCartController {
    @FXML
    private Label itemName;

    @FXML
    private Spinner<Integer> quantitySpinner;

    @FXML
    protected void onConfirmClick(ActionEvent event) {
        // Get the item name and quantity from the FXML elements
        String itemNameString = itemName.getText();
        int quantity = quantitySpinner.getValue();

        // Create a new product
        Product product = new Product();
        product.setProductName(itemNameString);

        // Here you would typically call a service method to add the product to the cart
        CartService cartService = new CartService(); // Create an instance of CartService
        cartService.addItem(product, quantity); // Call the addItem method

        // Get the current stage
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        // Close the dialog
        stage.close();
    }
}
