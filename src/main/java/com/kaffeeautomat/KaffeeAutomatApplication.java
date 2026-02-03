package com.kaffeeautomat;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class KaffeeAutomatApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                KaffeeAutomatApplication.class.getResource("kaffee-automat.fxml")
        );
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);
        stage.setTitle("KaffeeAutomat!");
        stage.setScene(scene);
        stage.show();
    }
}
