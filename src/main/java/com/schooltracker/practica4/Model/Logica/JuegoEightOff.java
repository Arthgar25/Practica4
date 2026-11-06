package com.schooltracker.practica4.Model.Logica;

import com.schooltracker.practica4.Model.CartaInglesa;
import com.schooltracker.practica4.Model.Mazo;
import com.schooltracker.practica4.Model.Palo;

public class JuegoEightOff {

    private Tablero tablero;
    private Mazo mazo;
    private boolean juegoTerminado;
    private boolean victoria;
    private HistorialMovimientos historial;

    public JuegoEightOff() {
        this.tablero = new Tablero();
        this.juegoTerminado = false;
        this.victoria = false;
        this.historial = new HistorialMovimientos();
        iniciarJuego();
    }

    public void iniciarJuego() {
        this.mazo = new Mazo();

        for (int i = 0; i < 6; i++) {
            for (int t = 0; t < 8; t++) {
                CartaInglesa carta = mazo.obtenerUnaCarta();
                if (carta != null) {
                    carta.makeFaceUp();
                    tablero.getTableau(t).insertarAlFrente(carta);
                }
            }
        }

        for (int r = 0; r < 4; r++) {
            CartaInglesa carta = mazo.obtenerUnaCarta();
            if (carta != null) {
                carta.makeFaceUp();
                tablero.setReserva(r, carta);
            }
        }
    }

    public boolean validarMovimientoTableau(CartaInglesa cartaAMover, CartaInglesa cartaTopeDestino) {
        if (cartaTopeDestino == null) {
            return true;
        }
        if (cartaAMover.tieneElMismoPalo(cartaTopeDestino.getPalo())) {
            return cartaAMover.getValor() == cartaTopeDestino.getValor() - 1;
        }
        return false;
    }

    public boolean validarMovimientoFundacion(CartaInglesa cartaAMover, int indexFundacion) {
        com.schooltracker.practica4.Model.ListaSimple fundacion = tablero.getFundacion(indexFundacion);
        int val = cartaAMover.getValor();

        if (fundacion.estaVacia()) {
            return val == 1;
        } else {
            CartaInglesa tope = (CartaInglesa) fundacion.obtener(fundacion.getTamano() - 1);
            boolean mismoPalo = cartaAMover.tieneElMismoPalo(tope.getPalo());
            boolean esSiguienteAscendente = cartaAMover.getValor() == tope.getValor() + 1;
            return mismoPalo && esSiguienteAscendente;
        }
    }

    public String buscarPista() {
        for (int i = 0; i < 8; i++) {
            if (!tablero.getTableau(i).estaVacia()) {
                CartaInglesa tope = (CartaInglesa) tablero.getTableau(i).obtener(tablero.getTableau(i).getTamano() - 1);
                for (int f = 0; f < 4; f++) {
                    if (validarMovimientoFundacion(tope, f)) {
                        return "Pista: Puedes mover " + tope + " del Tableau " + (i + 1) + " a la Fundación " + (f + 1);
                    }
                }
            }
        }

        for (int r = 0; r < 8; r++) {
            CartaInglesa cartaReserva = tablero.getReserva(r);
            if (cartaReserva != null) {
                for (int f = 0; f < 4; f++) {
                    if (validarMovimientoFundacion(cartaReserva, f)) {
                        return "Pista: Puedes mover " + cartaReserva + " de la Reserva " + (r + 1) + " a la Fundación " + (f + 1);
                    }
                }
            }
        }

        for (int i = 0; i < 8; i++) {
            if (!tablero.getTableau(i).estaVacia()) {
                CartaInglesa tope = (CartaInglesa) tablero.getTableau(i).obtener(tablero.getTableau(i).getTamano() - 1);
                for (int tDest = 0; tDest < 8; tDest++) {
                    if (i == tDest) continue;
                    var tableauDest = tablero.getTableau(tDest);
                    CartaInglesa topeDestino = tableauDest.estaVacia() ? null : (CartaInglesa) tableauDest.obtener(tableauDest.getTamano() - 1);
                    if (validarMovimientoTableau(tope, topeDestino)) {
                        return "Pista: Puedes mover " + tope + " del Tableau " + (i + 1) + " al Tableau " + (tDest + 1);
                    }
                }
            }
        }

        for (int r = 0; r < 8; r++) {
            CartaInglesa cartaReserva = tablero.getReserva(r);
            if (cartaReserva != null) {
                for (int tDest = 0; tDest < 8; tDest++) {
                    var tableauDest = tablero.getTableau(tDest);
                    CartaInglesa topeDestino = tableauDest.estaVacia() ? null : (CartaInglesa) tableauDest.obtener(tableauDest.getTamano() - 1);
                    if (validarMovimientoTableau(cartaReserva, topeDestino)) {
                        return "Pista: Puedes mover " + cartaReserva + " de la Reserva " + (r + 1) + " al Tableau " + (tDest + 1);
                    }
                }
            }
        }

        for (int i = 0; i < 8; i++) {
            if (!tablero.getTableau(i).estaVacia()) {
                CartaInglesa tope = (CartaInglesa) tablero.getTableau(i).obtener(tablero.getTableau(i).getTamano() - 1);
                for (int res = 0; res < 8; res++) {
                    if (tablero.getReserva(res) == null) {
                        return "Pista: Puedes mover " + tope + " del Tableau " + (i + 1) + " a la Reserva vacía " + (res + 1);
                    }
                }
            }
        }

        return "No hay movimientos válidos disponibles.";
    }

    public int[] buscarPistaIndices() {
        for (int i = 0; i < 8; i++) {
            if (!tablero.getTableau(i).estaVacia()) {
                CartaInglesa tope = (CartaInglesa) tablero.getTableau(i).obtener(tablero.getTableau(i).getTamano() - 1);
                for (int f = 0; f < 4; f++) {
                    if (validarMovimientoFundacion(tope, f)) {
                        return new int[]{0, i};
                    }
                }
            }
        }

        for (int r = 0; r < 8; r++) {
            CartaInglesa cartaReserva = tablero.getReserva(r);
            if (cartaReserva != null) {
                for (int f = 0; f < 4; f++) {
                    if (validarMovimientoFundacion(cartaReserva, f)) {
                        return new int[]{1, r};
                    }
                }
            }
        }

        for (int i = 0; i < 8; i++) {
            if (!tablero.getTableau(i).estaVacia()) {
                CartaInglesa tope = (CartaInglesa) tablero.getTableau(i).obtener(tablero.getTableau(i).getTamano() - 1);
                for (int tDest = 0; tDest < 8; tDest++) {
                    if (i == tDest) continue;
                    var tableauDest = tablero.getTableau(tDest);
                    CartaInglesa topeDestino = tableauDest.estaVacia() ? null : (CartaInglesa) tableauDest.obtener(tableauDest.getTamano() - 1);
                    if (validarMovimientoTableau(tope, topeDestino)) {
                        return new int[]{0, i};
                    }
                }
            }
        }

        for (int r = 0; r < 8; r++) {
            CartaInglesa cartaReserva = tablero.getReserva(r);
            if (cartaReserva != null) {
                for (int tDest = 0; tDest < 8; tDest++) {
                    var tableauDest = tablero.getTableau(tDest);
                    CartaInglesa topeDestino = tableauDest.estaVacia() ? null : (CartaInglesa) tableauDest.obtener(tableauDest.getTamano() - 1);
                    if (validarMovimientoTableau(cartaReserva, topeDestino)) {
                        return new int[]{1, r};
                    }
                }
            }
        }

        for (int i = 0; i < 8; i++) {
            if (!tablero.getTableau(i).estaVacia()) {
                CartaInglesa tope = (CartaInglesa) tablero.getTableau(i).obtener(tablero.getTableau(i).getTamano() - 1);
                for (int res = 0; res < 8; res++) {
                    if (tablero.getReserva(res) == null) {
                        return new int[]{0, i};
                    }
                }
            }
        }

        return null;
    }

    public String generarSnapshot() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 8; i++) {
            sb.append("T").append(i).append(":");
            var tab = tablero.getTableau(i);
            for (int j = 0; j < tab.getTamano(); j++) {
                CartaInglesa carta = (CartaInglesa) tab.obtener(j);
                if (carta != null) {
                    sb.append(carta.getValor()).append(",").append(carta.getPalo().name()).append("|");
                }
            }
            sb.append(";");
        }

        for (int i = 0; i < 8; i++) {
            sb.append("R").append(i).append(":");
            CartaInglesa carta = tablero.getReserva(i);
            if (carta != null) {
                sb.append(carta.getValor()).append(",").append(carta.getPalo().name());
            }
            sb.append(";");
        }

        for (int i = 0; i < 4; i++) {
            sb.append("F").append(i).append(":");
            var fund = tablero.getFundacion(i);
            for (int j = 0; j < fund.getTamano(); j++) {
                CartaInglesa carta = (CartaInglesa) fund.obtener(j);
                if (carta != null) {
                    sb.append(carta.getValor()).append(",").append(carta.getPalo().name()).append("|");
                }
            }
            sb.append(";");
        }

        return sb.toString();
    }

    public void restaurarSnapshot(String snapshot) {
        if (snapshot == null || snapshot.isEmpty()) return;

        for (int i = 0; i < 8; i++) {
            tablero.getTableau(i).vaciar();
            tablero.setReserva(i, null);
        }
        for (int i = 0; i < 4; i++) {
            tablero.getFundacion(i).vaciar();
        }

        String[] secciones = snapshot.split(";");
        for (String seccion : secciones) {
            if (seccion.isEmpty()) continue;
            String[] partes = seccion.split(":");
            String tipoIndex = partes[0];
            String datos = partes.length > 1 ? partes[1] : "";

            char tipo = tipoIndex.charAt(0);
            int index = Integer.parseInt(tipoIndex.substring(1));

            if (tipo == 'T') {
                if (!datos.isEmpty()) {
                    String[] cartasStr = datos.split("\\|");
                    for (String cStr : cartasStr) {
                        if (!cStr.isEmpty()) {
                            String[] vals = cStr.split(",");
                            int valor = Integer.parseInt(vals[0]);
                            Palo palo = Palo.valueOf(vals[1]);
                            String color = (palo == Palo.DIAMANTE || palo == Palo.CORAZON) ? "ROJO" : "NEGRO";
                            CartaInglesa carta = new CartaInglesa(valor, palo, color);
                            carta.makeFaceUp();
                            tablero.getTableau(index).agregar(carta);
                        }
                    }
                }
            } else if (tipo == 'R') {
                if (!datos.isEmpty()) {
                    String[] vals = datos.split(",");
                    int valor = Integer.parseInt(vals[0]);
                    Palo palo = Palo.valueOf(vals[1]);
                    String color = (palo == Palo.DIAMANTE || palo == Palo.CORAZON) ? "ROJO" : "NEGRO";
                    CartaInglesa carta = new CartaInglesa(valor, palo, color);
                    carta.makeFaceUp();
                    tablero.setReserva(index, carta);
                }
            } else if (tipo == 'F') {
                if (!datos.isEmpty()) {
                    String[] cartasStr = datos.split("\\|");
                    for (String cStr : cartasStr) {
                        if (!cStr.isEmpty()) {
                            String[] vals = cStr.split(",");
                            int valor = Integer.parseInt(vals[0]);
                            Palo palo = Palo.valueOf(vals[1]);
                            String color = (palo == Palo.DIAMANTE || palo == Palo.CORAZON) ? "ROJO" : "NEGRO";
                            CartaInglesa carta = new CartaInglesa(valor, palo, color);
                            carta.makeFaceUp();
                            tablero.getFundacion(index).agregar(carta);
                        }
                    }
                }
            }
        }
    }

    public HistorialMovimientos getHistorial() {
        return historial;
    }

    public boolean verificarFinJuego() {
        int totalCartasFundacion = 0;
        for (int i = 0; i < 4; i++) {
            totalCartasFundacion += tablero.getFundacion(i).getTamano();
        }
        if (totalCartasFundacion == 52) {
            victoria = true;
            juegoTerminado = true;
        }
        return juegoTerminado;
    }

    public Tablero getTablero() {
        return tablero;
    }

    public boolean isJuegoTerminado() {
        return juegoTerminado;
    }

    public boolean isVictoria() {
        return victoria;
    }
}