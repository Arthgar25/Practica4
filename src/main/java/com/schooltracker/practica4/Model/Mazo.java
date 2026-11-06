package com.schooltracker.practica4.Model;

public class Mazo {
    private ListaDobleCircular cartas;

    public Mazo() {
        this.cartas = new ListaDobleCircular();
        llenar();
        // Nota: Para mezclar en una lista doble circular,
        // puedes implementar un método de mezcla interno o adaptar las cartas.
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
        // Llena las 52 cartas estándar (del 2 al 14 por cada palo)
        for (int i = 2; i <= 14; i++) {
            for (Palo palo : Palo.values()) {
                CartaInglesa c = new CartaInglesa(i, palo, palo.getColor());
                cartas.insertar(c);
            }
        }
    }

    @Override
    public String toString() {
        // Opcional: recorrer la lista doble circular para imprimir
        return "Mazo de Cartas (Lista Doble Circular)";
    }
}