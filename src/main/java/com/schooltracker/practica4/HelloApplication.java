package com.schooltracker.practica4;

import com.schooltracker.practica4.Model.Logica.JuegoEightOff;
import com.schooltracker.practica4.View.MainScreen;
import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // Model
        JuegoEightOff juegoEightOff = new JuegoEightOff();

        // View
        MainScreen root = new MainScreen(
                juegoEightOff.getTablero().getTableaus(),
                juegoEightOff.getTablero().getReservas(),
                juegoEightOff.getTablero().getFundaciones()
        );

        // Controller
        HelloController controller = new HelloController(root, juegoEightOff);

        controller.iniciarInterfaz(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}