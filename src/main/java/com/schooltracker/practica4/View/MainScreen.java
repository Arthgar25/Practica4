package com.schooltracker.practica4.View;

import com.schooltracker.practica4.Model.CartaInglesa;
import com.schooltracker.practica4.Model.ListaSimple;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class MainScreen extends BorderPane {

    private ListaSimple[] tableausListas;
    private CartaInglesa[] reservasArray;
    private ListaSimple[] fundacionesListas;

    private CartaUI[] reservasUIList = new CartaUI[8];
    private Pane[] reservasPaneles = new Pane[8];
    private CartaUI[] fundacionesUIList = new CartaUI[4];
    private Pane[] fundacionesPaneles = new Pane[4];
    private TableroUI[] tableausUIList = new TableroUI[8];

    private Button btnUndo;
    private Button btnHint;

    public MainScreen(ListaSimple[] tableausListas, CartaInglesa[] reservasArray, ListaSimple[] fundacionesListas) {
        this.tableausListas = tableausListas;
        this.reservasArray = reservasArray;
        this.fundacionesListas = fundacionesListas;

        setStyle("-fx-background-color: #0b6623;");
        inicializarZonas();
    }

    private void inicializarZonas() {
        HBox topPanel = new HBox(15);
        topPanel.setPadding(new Insets(15));

        for (int i = 0; i < 8; i++) {
            Pane espacioReserva = crearEspacioVacio();
            reservasPaneles[i] = espacioReserva;

            if (reservasArray != null && reservasArray[i] != null) {
                CartaUI cartaUI = new CartaUI(reservasArray[i]);
                reservasUIList[i] = cartaUI;
                espacioReserva.getChildren().add(cartaUI);
            }
            topPanel.getChildren().add(espacioReserva);
        }

        HBox controlBox = new HBox(10);
        controlBox.setPadding(new Insets(0, 0, 0, 20));
        btnUndo = new Button("Undo");
        btnHint = new Button("Hint");

        btnUndo.setStyle("-fx-font-weight: bold; -fx-cursor: hand;");
        btnHint.setStyle("-fx-font-weight: bold; -fx-cursor: hand;");

        controlBox.getChildren().addAll(btnUndo, btnHint);
        topPanel.getChildren().add(controlBox);

        setTop(topPanel);

        VBox rightPanel = new VBox(15);
        rightPanel.setPadding(new Insets(15));

        for (int i = 0; i < 4; i++) {
            Pane espacioFundacion = crearEspacioVacio();
            fundacionesPaneles[i] = espacioFundacion;

            if (fundacionesListas != null && fundacionesListas[i] != null && !fundacionesListas[i].estaVacia()) {
                CartaInglesa tope = (CartaInglesa) fundacionesListas[i].obtener(fundacionesListas[i].getTamano() - 1);
                CartaUI cartaUI = new CartaUI(tope);
                fundacionesUIList[i] = cartaUI;
                espacioFundacion.getChildren().add(cartaUI);
            }
            rightPanel.getChildren().add(espacioFundacion);
        }
        setRight(rightPanel);

        HBox centerPanel = new HBox(15);
        centerPanel.setPadding(new Insets(20));

        for (int i = 0; i < 8; i++) {
            TableroUI tableroUI = new TableroUI(tableausListas[i]);
            tableausUIList[i] = tableroUI;
            centerPanel.getChildren().add(tableroUI);
        }

        setCenter(centerPanel);
    }

    private Pane crearEspacioVacio() {
        Pane pane = new Pane();
        pane.setPrefSize(80, 115);
        Rectangle fondo = new Rectangle(80, 115);
        fondo.setFill(Color.web("#09521c"));
        fondo.setArcWidth(10);
        fondo.setArcHeight(10);
        fondo.setStroke(Color.web("#053610"));
        fondo.setStrokeWidth(2);
        pane.getChildren().add(fondo);
        return pane;
    }

    public void setOnReservaClicked(int indice, EventHandler<? super MouseEvent> handler) {
        if (reservasUIList[indice] != null) {
            reservasUIList[indice].setOnCartaClicked(handler);
        } else if (reservasPaneles[indice] != null) {
            reservasPaneles[indice].setOnMouseClicked(handler);
        }
    }

    public void setOnFundacionClicked(int indice, EventHandler<? super MouseEvent> handler) {
        if (fundacionesUIList[indice] != null) {
            fundacionesUIList[indice].setOnCartaClicked(handler);
        } else if (fundacionesPaneles[indice] != null) {
            fundacionesPaneles[indice].setOnMouseClicked(handler);
        }
    }

    public void setOnTableauTopeClicked(int indice, EventHandler<? super MouseEvent> handler) {
        if (tableausUIList[indice] != null) {
            tableausUIList[indice].setOnTopeClicked(handler);
        }
    }

    public void setOnUndoClicked(EventHandler<ActionEvent> handler) {
        btnUndo.setOnAction(handler);
    }

    public void setOnHintClicked(EventHandler<ActionEvent> handler) {
        btnHint.setOnAction(handler);
    }

    public CartaUI getReservaUI(int indice) {
        if (indice >= 0 && indice < reservasUIList.length) {
            return reservasUIList[indice];
        }
        return null;
    }

    public CartaUI getTableauTopeUI(int indice) {
        if (indice >= 0 && indice < tableausUIList.length) {
            if (tableausUIList[indice] != null) {
                return tableausUIList[indice].getCartaUITope();
            }
        }
        return null;
    }
}