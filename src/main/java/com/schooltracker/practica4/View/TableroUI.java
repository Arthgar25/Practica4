package com.schooltracker.practica4.View;

import com.schooltracker.practica4.Model.CartaInglesa;
import com.schooltracker.practica4.Model.ListaSimple;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class TableroUI extends Pane {

    private ListaSimple listaCartas;
    private static final double CARD_WIDTH = 80;
    private static final double CARD_HEIGHT = 115;
    private static final double VERTICAL_OFFSET = 30;

    private CartaUI cartaUITope;
    private Pane espacioVacioTope;

    public TableroUI(ListaSimple listaCartas) {
        this.listaCartas = listaCartas;

        setPrefWidth(CARD_WIDTH + 20);
        setPrefHeight(CARD_HEIGHT + (6 * VERTICAL_OFFSET));

        dibujarCartas();
    }

    public void dibujarCartas() {
        getChildren().clear();

        if (listaCartas == null || listaCartas.estaVacia()) {
            Pane pane = new Pane();
            pane.setPrefSize(CARD_WIDTH, CARD_HEIGHT);
            pane.setLayoutX(5);
            pane.setLayoutY(0);

            Rectangle fondo = new Rectangle(CARD_WIDTH, CARD_HEIGHT);
            fondo.setFill(Color.web("#09521c"));
            fondo.setArcWidth(10);
            fondo.setArcHeight(10);
            fondo.setStroke(Color.web("#053610"));
            fondo.setStrokeWidth(2);

            pane.getChildren().add(fondo);
            espacioVacioTope = pane;
            cartaUITope = null;
            getChildren().add(pane);
            return;
        }

        espacioVacioTope = null;
        int tamano = listaCartas.getTamano();
        for (int i = 0; i < tamano; i++) {
            Object obj = listaCartas.obtener(i);
            if (obj instanceof CartaInglesa carta) {
                carta.makeFaceUp();
                CartaUI cartaUI = new CartaUI(carta);

                cartaUI.setLayoutX(5);
                cartaUI.setLayoutY(i * VERTICAL_OFFSET);

                if (i == tamano - 1) {
                    cartaUITope = cartaUI;
                }

                getChildren().add(cartaUI);
            }
        }
    }

    public void setOnTopeClicked(EventHandler<? super MouseEvent> eventHandler) {
        if (cartaUITope != null) {
            cartaUITope.setOnCartaClicked(eventHandler);
        } else if (espacioVacioTope != null) {
            espacioVacioTope.setOnMouseClicked(eventHandler);
        }
    }

    public CartaUI getCartaUITope() {
        return cartaUITope;
    }
}