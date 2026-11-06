package com.schooltracker.practica4.Model;

public class ListaSimple {
    private Nodo cabeza;
    private int tamano;

    public ListaSimple() {
        this.cabeza = null;
        this.tamano = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public void agregar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (estaVacia()) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
        tamano++;
    }

    public void insertarAlFrente(Object dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.setSiguiente(cabeza);
        cabeza = nuevo;
        tamano++;
    }

    public Object eliminarUltimo() {
        if (estaVacia()) {
            return null;
        }
        if (cabeza.getSiguiente() == null) {
            Object dato = cabeza.getDato();
            cabeza = null;
            tamano--;
            return dato;
        }
        Nodo actual = cabeza;
        while (actual.getSiguiente().getSiguiente() != null) {
            actual = actual.getSiguiente();
        }
        Object dato = actual.getSiguiente().getDato();
        actual.setSiguiente(null);
        tamano--;
        return dato;
    }

    public Object obtener(int indice) {
        if (indice < 0 || indice >= tamano) {
            return null;
        }
        Nodo actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getDato();
    }

    public void vaciar() {
        cabeza = null;
        tamano = 0;
    }

    public int getTamano() {
        return tamano;
    }
}