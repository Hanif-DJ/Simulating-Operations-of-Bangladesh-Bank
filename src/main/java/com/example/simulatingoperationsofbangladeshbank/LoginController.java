package com.example.simulatingoperationsofbangladeshbank;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import java.io.IOException;

public class LoginController
{
    @javafx.fxml.FXML
    private TextField userIdTextField;
    @javafx.fxml.FXML
    private PasswordField passwordField;
    @javafx.fxml.FXML
    private Label errorLabel;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void loginButtonOA(ActionEvent actionEvent) throws IOException {
        String userId=userIdTextField.getText();
        String pass= passwordField.getText();

        if (userId.isEmpty()||pass.isEmpty()){
            errorLabel.setText("enter id and password");
        }
        String target=null;
        if(userId.equalsIgnoreCase("GOV1") &&pass.equals("2234")){
            target="abuhanif/Governor.fxml";
        } else if (userId.equalsIgnoreCase("DeputyG2")&&pass.equals("4331")) {
            target="abuhanif/DeputyGovernor.fxml";

        }
        if (target==null) {
            passwordField.clear();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Incorrect ID or Password.");
            alert.showAndWait();
            return;
        }
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(target));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
}