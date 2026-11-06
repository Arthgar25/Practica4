package com.schooltracker.practica4.View;

import com.schooltracker.practica4.Model.CartaInglesa;
import com.schooltracker.practica4.Model.ListaSimple;
import com.schooltracker.practica4.Model.Nodo;
import javafx.scene.layout.Pane;

public class TableroUI extends Pane {

    private ListaSimple listaCartas;
    private static final double CARD_WIDTH = 80;
    private static final double CARD_HEIGHT = 115;
    private static final double VERTICAL_OFFSET = 30;

    public TableroUI(ListaSimple listaCartas) {
        this.listaCartas = listaCartas;

        setPrefWidth(CARD_WIDTH + 20);
        setPrefHeight(CARD_HEIGHT + (6 * VERTICAL_OFFSET));

        dibujarCartas();
    }

    public void dibujarCartas() {
        getChildren().clear();

        if (listaCartas == null || listaCartas.estaVacia()) {
            return;
        }

        int index = 0;

        for (int i = 0; i < listaCartas.getTamano(); i++) {
            Object obj = listaCartas.obtener(i);
            if (obj instanceof CartaInglesa carta) {
                carta.makeFaceUp();
                CartaUI cartaUI = new CartaUI(carta);

                cartaUI.setLayoutX(5);
                cartaUI.setLayoutY(index * VERTICAL_OFFSET);

                getChildren().add(cartaUI);
                index++;
            }
        }
    }
}