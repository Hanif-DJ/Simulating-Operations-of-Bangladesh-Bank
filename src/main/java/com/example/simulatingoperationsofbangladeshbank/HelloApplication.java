package com.example.simulatingoperationsofbangladeshbank;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        /*User-3: ZahidulHaque/ExecutiveDirectorView.fxml*/
        /*User-3: ZahidulHaque/BankSupervisionOfficerView.fxml*/
        /*For User login: LoginView.fxml*/
        /*User: /com.example.simulatingoperationsofbangladeshbank*/
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/simulatingoperationsofbangladeshbank/LoginView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("BangladeshBank");
        stage.setScene(scene);
        stage.show();
    }
}
