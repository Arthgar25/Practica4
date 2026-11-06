package com.schooltracker.practica4.Model.Logica;

import com.schooltracker.practica4.Model.CartaInglesa;
import com.schooltracker.practica4.Model.ListaSimple;

public class HistorialMovimientos {

    private NodoHistorial cima;

    private static class NodoHistorial {
        private String estadoSnapshot; // O un objeto que guarde el estado del tablero
        private NodoHistorial siguiente;

        public NodoHistorial(String estadoSnapshot) {
            this.estadoSnapshot = estadoSnapshot;
            this.siguiente = null;
        }

        public String getEstadoSnapshot() {
            return estadoSnapshot;
        }
    }

    public void guardarEstado(String snapshot) {
        NodoHistorial nuevo = new NodoHistorial(snapshot);
        nuevo.siguiente = cima;
        cima = nuevo;
    }

    public String recuperarUltimoEstado() {
        if (estaVacia()) {
            return null;
        }
        String estado = cima.getEstadoSnapshot();
        cima = cima.siguiente;
        return estado;
    }

    public boolean estaVacia() {
        return cima == null;
    }
}