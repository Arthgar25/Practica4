package com.schooltracker.practica4.Model;

public class Tablero {

    private ListaSimple[] tableaus;     // 8 pilas de tablero
    private CartaInglesa[] reservas;    // 8 espacios de reserva (cada uno guarda 1 carta)
    private ListaSimple[] fundaciones;  // 4 pilas de fundación

    public Tablero() {
        // 1. Inicializar los 8 tableaus con tus Listas Simples
        tableaus = new ListaSimple[8];
        for (int i = 0; i < 8; i++) {
            tableaus[i] = new ListaSimple();
        }

        // 2. Inicializar los 8 espacios de reserva (comienzan en null)
        reservas = new CartaInglesa[8];

        // 3. Inicializar las 4 fundaciones
        fundaciones = new ListaSimple[4];
        for (int i = 0; i < 4; i++) {
            fundaciones[i] = new ListaSimple();
        }
    }

    public ListaSimple[] getTableaus() {
        return tableaus;
    }

    public ListaSimple getTableau(int indice) {
        if (indice >= 0 && indice < 8) {
            return tableaus[indice];
        }
        return null;
    }

    public CartaInglesa[] getReservas() {
        return reservas;
    }

    public CartaInglesa getReserva(int indice) {
        if (indice >= 0 && indice < 8) {
            return reservas[indice];
        }
        return null;
    }

    public void setReserva(int indice, CartaInglesa carta) {
        if (indice >= 0 && indice < 8) {
            reservas[indice] = carta;
        }
    }

    public ListaSimple[] getFundaciones() {
        return fundaciones;
    }

    public ListaSimple getFundacion(int indice) {
        if (indice >= 0 && indice < 4) {
            return fundaciones[indice];
        }
        return null;
    }
}
