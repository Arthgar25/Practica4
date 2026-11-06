package com.schooltracker.practica4;

import com.schooltracker.practica4.Model.JuegoEightOff;
import com.schooltracker.practica4.View.MainScreen;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // Model
        JuegoEightOff juegoEightOff = new JuegoEightOff();
        // View
        MainScreen root = new MainScreen(juegoEightOff.getTablero().getTableaus());
        // Controller
        HelloController controller = new HelloController(root, juegoEightOff);
        Scene scene = new Scene(root, 320, 240);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
