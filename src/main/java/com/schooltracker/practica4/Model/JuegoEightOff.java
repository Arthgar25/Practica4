package com.schooltracker.practica4.Model;

public class JuegoEightOff {

    private Tablero tablero;
    private Mazo mazo;
    private boolean juegoTerminado;
    private boolean victoria;

    public JuegoEightOff() {
        this.tablero = new Tablero();
        this.juegoTerminado = false;
        this.victoria = false;
        iniciarJuego();
    }

    /**
     * Inicializa el juego según las reglas de Eight Off:
     * - 48 cartas repartidas en 8 tableaus (6 cartas por tableau), todas boca arriba.
     * - 4 cartas repartidas en las primeras 4 reservas.
     */
    public void iniciarJuego() {
        this.mazo = new Mazo();

        // 1. Repartir 48 cartas en los 8 tableaus (6 filas)
        for (int i = 0; i < 6; i++) {
            for (int t = 0; t < 8; t++) {
                CartaInglesa carta = mazo.obtenerUnaCarta();
                if (carta != null) {
                    carta.makeFaceUp(); // Las cartas del tableau se ven
                    tablero.getTableau(t).insertarAlFrente(carta);
                }
            }
        }

        // 2. Repartir las 4 cartas restantes en las primeras 4 reservas
        for (int r = 0; r < 4; r++) {
            CartaInglesa carta = mazo.obtenerUnaCarta();
            if (carta != null) {
                carta.makeFaceUp(); // La reserva también es visible
                tablero.setReserva(r, carta);
            }
        }
    }

    /**
     * Valida si se puede mover una carta basándose en los métodos
     * que ya programaste en Carta (como esLaSiguiente, tieneElMismoPalo, etc.).
     */
    public boolean validarMovimientoTableau(CartaInglesa cartaAMover, CartaInglesa cartaTopeDestino) {
        if (cartaAMover.tieneElMismoPalo(cartaTopeDestino.getPalo())) {
            return cartaTopeDestino.esLaSiguiente(cartaAMover);
        }
        return false;
    }

    public String darPista() {
        return "Pista: Intenta mover una carta disponible a una fundación o tableau compatible.";
    }

    public boolean verificarFinJuego() {
        return juegoTerminado;
    }

    public Tablero getTablero() {
        return tablero;
    }
}