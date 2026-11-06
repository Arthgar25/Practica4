package com.schooltracker.practica4;

import com.schooltracker.practica4.Model.JuegoEightOff;
import com.schooltracker.practica4.Model.Tablero;
import com.schooltracker.practica4.View.MainScreen;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloController {
    private MainScreen mainScreenView;
    private JuegoEightOff juegoEightOff;

    public HelloController(MainScreen mainScreenView, JuegoEightOff juegoEightOff) {
        this.mainScreenView = mainScreenView;
        this.juegoEightOff = juegoEightOff;

        // Opcional: Aquí el controlador puede conectar acciones de la vista con la lógica del juego
    }

    public void iniciarInterfaz(Stage primaryStage){
        Scene scene = new Scene(mainScreenView, 1024, 768);
        primaryStage.setTitle("Eight Off - Práctica 4");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Tablero getTableroModel() {
        return juegoEightOff.getTablero();
    }
}