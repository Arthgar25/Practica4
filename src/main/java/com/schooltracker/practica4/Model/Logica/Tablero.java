package com.schooltracker.practica4.Model.Logica;

import com.schooltracker.practica4.Model.CartaInglesa;
import com.schooltracker.practica4.Model.ListaSimple;

public class Tablero {

    private ListaSimple[] tableaus;
    private CartaInglesa[] reservas;
    private ListaSimple[] fundaciones;

    public Tablero() {
        tableaus = new ListaSimple[8];
        for (int i = 0; i < 8; i++) {
            tableaus[i] = new ListaSimple();
        }

        reservas = new CartaInglesa[8];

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