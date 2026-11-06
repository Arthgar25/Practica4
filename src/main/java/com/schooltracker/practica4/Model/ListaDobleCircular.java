package com.schooltracker.practica4.Model;

public class ListaDobleCircular {
    private NodoDoble cabeza;
    private int tamano;

    public ListaDobleCircular() {
        this.cabeza = null;
        this.tamano = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    // Inserta un elemento manteniendo la propiedad circular doble
    public void insertar(Object dato) {
        NodoDoble nuevo = new NodoDoble(dato);
        if (estaVacia()) {
            cabeza = nuevo;
            cabeza.setSiguiente(cabeza);
            cabeza.setAnterior(cabeza);
        } else {
            NodoDoble ultimo = cabeza.getAnterior();

            ultimo.setSiguiente(nuevo);
            nuevo.setAnterior(ultimo);

            nuevo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevo);
        }
        tamano++;
    }

    // Elimina el nodo de la cabeza actual
    public Object eliminar() {
        if (estaVacia()) {
            return null;
        }
        Object dato = cabeza.getDato();
        if (tamano == 1) {
            cabeza = null;
        } else {
            NodoDoble ultimo = cabeza.getAnterior();
            NodoDoble siguiente = cabeza.getSiguiente();

            ultimo.setSiguiente(siguiente);
            siguiente.setAnterior(ultimo);
            cabeza = siguiente;
        }
        tamano--;
        return dato;
    }

    public int getTamano() {
        return tamano;
    }

    public NodoDoble getCabeza() {
        return cabeza;
    }
}