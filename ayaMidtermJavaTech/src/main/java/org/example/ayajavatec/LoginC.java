package org.example.ayajavatec;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.ayajavatec.UserData;

import java.io.IOException;

import static org.example.ayajavatec.DB.getUserData;
import static org.example.ayajavatec.DB.validate;

public class LoginC {

    @FXML
    private TextField emailI;
    @FXML
    private TextField passwordI;

    @FXML
    private void onLogInClick() throws IOException {
        String mail = emailI.getText();
        String password = passwordI.getText();

        // checks if the email and password are valid
        if (validate(mail, password)) {
            // getUserData returns UserData object
            new UserData(getUserData(mail, password));
            FXMLLoader loader = new FXMLLoader(getClass().getResource("HomePage.fxml"));
            Stage stage = new Stage();
            stage.setResizable(false);
            stage.setTitle("HomePage");
            Scene scene = new Scene(loader.load(), 1080, 647);
            stage.setScene(scene);
            stage.show();
            Stage currentStage = (Stage) emailI.getScene().getWindow();
            currentStage.close();
        }
    }

    @FXML
    private void onSignUpClick() throws IOException {
        Stage newStage = new Stage();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("SignUp.fxml"));
        newStage.setScene(new Scene(loader.load(), 631, 592));
        newStage.show();

        Stage currentStage = (Stage) emailI.getScene().getWindow();
        currentStage.close();
    }

}

