package org.example.ayajavatec;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.ayajavatec.UserData;

import java.io.IOException;

import static org.example.ayajavatec.DB.insertUser;

public class SignUp {


    @FXML
    private TextField addressI;

    @FXML
    private TextField cPasswordI;

    @FXML
    private TextField emailI;

    @FXML
    private Label errorL;

    @FXML
    private TextField fName;

    @FXML
    private TextField lName;

    @FXML
    private TextField passwordI;

    @FXML
    private TextField phoneI;


    @FXML
    void onSignUpClick() throws IOException {
        String email = emailI.getText();
        String password = passwordI.getText();
        String cPassword = cPasswordI.getText();
        String firstName = fName.getText();
        String lastName = lName.getText();
        String address = addressI.getText();
        String phone = phoneI.getText();

        if(email.isEmpty() || password.isEmpty() || cPassword.isEmpty() || firstName.isEmpty()
                || lastName.isEmpty() || address.isEmpty() || phone.isEmpty()){
            errorL.setText("Please fill all the fields");
            return;
        }

        if(!password.equals(cPassword)){
            errorL.setText("Passwords do not match");
            return;
        }

        // Returns true if it successfully registers the user (yaane bel catch hete return false)
        if (insertUser(email, password, firstName, lastName, address, phone)) {
            // create new user
            new UserData(0,email, password, firstName, lastName, address, phone);
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Login.fxml"));
            Stage stage = new Stage();
            stage.setResizable(false);
            stage.setTitle("Log In");
            Scene scene = new Scene(loader.load(),766 ,  403);
            stage.setScene(scene);
            Stage currentStage = (Stage) fName.getScene().getWindow();
            currentStage.close();
            stage.show();
        }else {
            errorL.setText("User already exists");
        }
    }

    @FXML
    void onLogInClick() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Login.fxml"));
        Stage stage = new Stage();
        stage.setResizable(false);
        stage.setTitle("Log In");
        Scene scene = new Scene(loader.load(), 766, 403);
        stage.setScene(scene);
        Stage currentStage = (Stage) fName.getScene().getWindow();
        stage.show();
        currentStage.close();
    }

}
