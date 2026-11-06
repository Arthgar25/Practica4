package com.schooltracker.practica4.View;

import com.schooltracker.practica4.Model.ListaSimple;
import javafx.geometry.Insets;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

public class MainScreen extends BorderPane {

    private ListaSimple[] tableausListas;

    // Ahora recibe un arreglo de ListaSimple en lugar del objeto Tablero
    public MainScreen(ListaSimple[] tableausListas) {
        this.tableausListas = tableausListas;
        setStyle("-fx-background-color: #0b6623;");
        inicializarZonas();
    }

    private void inicializarZonas() {
        HBox topPanel = new HBox(10);
        topPanel.setPadding(new Insets(15));
        setTop(topPanel);

        HBox centerPanel = new HBox(15);
        centerPanel.setPadding(new Insets(20));

        for (int i = 0; i < 8; i++) {
            // Solo dibuja la lista simple que le pasaron
            TableroUI tableroUI = new TableroUI(tableausListas[i]);
            centerPanel.getChildren().add(tableroUI);
        }

        setCenter(centerPanel);
    }
}