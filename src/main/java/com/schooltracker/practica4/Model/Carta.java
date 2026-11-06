package com.schooltracker.practica4.Model;

public abstract class Carta implements Comparable<Carta> {
    private int valor;
    protected Palo palo;
    private String color;
    private int valorBajo;
    private boolean faceup;

    public Carta(int valor, Palo palo, String color) {
        if (valor == 14) {
            this.valor = 1;
        } else {
            this.valor = valor;
        }
        this.palo = palo;
        this.color = color;
        this.valorBajo = this.valor;

        faceup = false;
    }

    public void makeFaceDown() {
        faceup = false;
    }

    public void makeFaceUp() {
        faceup = true;
    }

    public boolean isFaceup() {
        return faceup;
    }

    public String toString() {
        if (!faceup) {
            return "@";
        }
        return switch (valor) {
            case 1 -> "A" + palo.getFigura();
            case 11 -> "J" + palo.getFigura();
            case 12 -> "Q" + palo.getFigura();
            case 13 -> "K" + palo.getFigura();
            case 15 -> "Joker";
            default -> "" + valor + palo.getFigura();
        };
    }

    public boolean tieneElMismoValor(Carta carta) {
        return valor == carta.valor;
    }

    public boolean tieneElMismoPalo(Palo palo) {
        return this.palo.equals(palo);
    }

    public boolean esLaSiguiente(Carta carta) {
        return this.valor == carta.valor + 1;
    }

    public int getValor() {
        return valor;
    }

    public Palo getPalo() {
        return palo;
    }

    public String getColor() {
        return color;
    }

    public int getValorBajo() {
        return valorBajo;
    }
}