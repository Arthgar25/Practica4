package com.schooltracker.practica4.Model;

import java.util.ArrayList;
import java.util.Collections;

public class Mazo {
    private ListaDobleCircular cartas;

    public Mazo() {
        this.cartas = new ListaDobleCircular();
        llenar();
        mezclar();
    }

    public ListaDobleCircular getCartas() {
        return cartas;
    }

    public CartaInglesa obtenerUnaCarta() {
        if (!cartas.estaVacia()) {
            return (CartaInglesa) cartas.eliminar();
        }
        return null;
    }

    private void llenar() {
        for (int i = 2; i <= 14; i++) {
            for (Palo palo : Palo.values()) {
                CartaInglesa c = new CartaInglesa(i, palo, palo.getColor());
                cartas.insertar(c);
            }
        }
    }

    private void mezclar() {
        // 1. Creamos una lista auxiliar temporal en memoria
        ArrayList<CartaInglesa> listaTemporal = new ArrayList<>();

        // 2. Extraemos todas las cartas de la lista doble circular y las guardamos en el ArrayList
        while (!cartas.estaVacia()) {
            CartaInglesa carta = (CartaInglesa) cartas.eliminar();
            if (carta != null) {
                listaTemporal.add(carta);
            }
        }

        // 3. Mezclamos aleatoriamente usando Collections.shuffle
        Collections.shuffle(listaTemporal);

        // 4. Volvemos a insertar las cartas ya mezcladas de regreso a la ListaDobleCircular
        for (CartaInglesa carta : listaTemporal) {
            cartas.insertar(carta);
        }
    }
}