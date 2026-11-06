package com.schooltracker.practica4;

import com.schooltracker.practica4.Model.CartaInglesa;
import com.schooltracker.practica4.Model.Logica.JuegoEightOff;
import com.schooltracker.practica4.Model.Logica.Tablero;
import com.schooltracker.practica4.View.CartaUI;
import com.schooltracker.practica4.View.MainScreen;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class HelloController {

    private MainScreen mainScreenView;
    private JuegoEightOff juegoEightOff;

    private CartaInglesa cartaSeleccionada = null;
    private CartaUI cartaUIPrevia = null;
    private int origenIndex = -1;
    private boolean esOrigenReserva = false;

    public HelloController(MainScreen mainScreenView, JuegoEightOff juegoEightOff) {
        this.mainScreenView = mainScreenView;
        this.juegoEightOff = juegoEightOff;

        inicializarListenersVista();
        inicializarBotonesControl();
    }

    private void inicializarListenersVista() {
        Tablero tablero = juegoEightOff.getTablero();

        for (int i = 0; i < 8; i++) {
            final int index = i;
            mainScreenView.setOnReservaClicked(index, event -> {
                CartaInglesa cartaReserva = tablero.getReserva(index);
                if (event.getSource() instanceof CartaUI cartaUI) {
                    manejarClicCarta(cartaReserva, cartaUI, index, true, false);
                } else if (event.getSource() instanceof Pane) {
                    manejarClicCarta(null, null, index, true, false);
                }
            });
        }

        for (int i = 0; i < 8; i++) {
            final int index = i;
            var tableau = tablero.getTableau(index);
            CartaInglesa cartaTope = tableau.estaVacia() ? null : (CartaInglesa) tableau.obtener(tableau.getTamano() - 1);

            mainScreenView.setOnTableauTopeClicked(index, event -> {
                if (event.getSource() instanceof CartaUI cartaUI) {
                    manejarClicCarta(cartaTope, cartaUI, index, false, false);
                } else if (event.getSource() instanceof Pane) {
                    manejarClicCarta(null, null, index, false, false);
                }
            });
        }

        for (int i = 0; i < 4; i++) {
            final int index = i;
            var fundacion = tablero.getFundacion(index);
            CartaInglesa cartaFundacionTope = fundacion.estaVacia() ? null : (CartaInglesa) fundacion.obtener(fundacion.getTamano() - 1);

            mainScreenView.setOnFundacionClicked(index, event -> {
                if (event.getSource() instanceof CartaUI cartaUI) {
                    manejarClicCarta(cartaFundacionTope, cartaUI, index, false, true);
                } else if (event.getSource() instanceof Pane) {
                    manejarClicCarta(null, null, index, false, true);
                }
            });
        }
    }

    private void inicializarBotonesControl() {
        mainScreenView.setOnUndoClicked(event -> {
            String ultimoEstado = juegoEightOff.getHistorial().recuperarUltimoEstado();
            if (ultimoEstado != null) {
                juegoEightOff.restaurarSnapshot(ultimoEstado);
                limpiarSeleccion();
                refrescarVista();
                System.out.println("Undo ejecutado con éxito.");
            } else {
                System.out.println("No hay más movimientos en el historial para deshacer.");
            }
        });

        mainScreenView.setOnHintClicked(event -> {
            String pista = juegoEightOff.buscarPista();
            System.out.println(pista);

            int[] indices = juegoEightOff.buscarPistaIndices();
            if (indices != null) {
                int tipo = indices[0];
                int index = indices[1];
                CartaUI cartaUI = (tipo == 0) ? mainScreenView.getTableauTopeUI(index) : mainScreenView.getReservaUI(index);
                if (cartaUI != null) {
                    cartaUI.aplicarEfectoHint();
                }
            }
        });
    }

    public void iniciarInterfaz(Stage primaryStage) {
        Scene scene = new Scene(mainScreenView, 1024, 768);
        primaryStage.setTitle("Eight Off - Práctica 4");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public void manejarClicCarta(CartaInglesa cartaDestino, CartaUI cartaUI, int destinoIndex, boolean esDestinoReserva, boolean esDestinoFundacion) {
        if (cartaSeleccionada == null) {
            if (cartaDestino == null) {
                System.out.println("Clic en espacio vacío como origen. Ignorado.");
                return;
            }
            cartaSeleccionada = cartaDestino;
            cartaUIPrevia = cartaUI;
            origenIndex = destinoIndex;
            esOrigenReserva = esDestinoReserva;

            cartaUI.aplicarEfectoGlow();
            System.out.println("Origen seleccionado -> Carta: " + cartaDestino + " | Es reserva: " + esOrigenReserva + " | Índice: " + origenIndex);
        } else {
            if (cartaUIPrevia == cartaUI) {
                cartaUI.removerEfectoGlow();
                limpiarSeleccion();
                System.out.println("Selección cancelada.");
            } else {
                System.out.println("Intentando mover desde [Origen Index: " + origenIndex + ", Es Reserva: " + esOrigenReserva + "] hacia [Destino Index: " + destinoIndex + ", Es Reserva: " + esDestinoReserva + ", Es Fundación: " + esDestinoFundacion + ", Carta Destino: " + cartaDestino + "]");

                String estadoActual = juegoEightOff.generarSnapshot();
                boolean movimientoValido = validarYEjecutarMovimiento(origenIndex, esOrigenReserva, destinoIndex, esDestinoReserva, esDestinoFundacion);

                if (movimientoValido) {
                    juegoEightOff.getHistorial().guardarEstado(estadoActual);
                    System.out.println("¡Movimiento exitoso!");
                    cartaUIPrevia.removerEfectoGlow();
                    limpiarSeleccion();
                    refrescarVista();

                    if (juegoEightOff.verificarFinJuego()) {
                        System.out.println("¡FELICIDADES, HAS GANADO EL JUEGO!");
                    }
                } else {
                    if (cartaUI != null) {
                        cartaUI.mostrarErrorMovimiento();
                    }
                    cartaUIPrevia.removerEfectoGlow();
                    limpiarSeleccion();
                    System.out.println("Movimiento inválido.");
                }
            }
        }
    }

    private boolean validarYEjecutarMovimiento(int oIndex, boolean oReserva, int dIndex, boolean dReserva, boolean dFundacion) {
        Tablero tablero = juegoEightOff.getTablero();

        try {
            CartaInglesa cartaOrigen = oReserva ? tablero.getReserva(oIndex) : (CartaInglesa) tablero.getTableau(oIndex).obtener(tablero.getTableau(oIndex).getTamano() - 1);
            if (cartaOrigen == null) return false;

            if (dFundacion) {
                if (juegoEightOff.validarMovimientoFundacion(cartaOrigen, dIndex)) {
                    if (oReserva) {
                        tablero.setReserva(oIndex, null);
                    } else {
                        tablero.getTableau(oIndex).eliminarUltimo();
                    }
                    tablero.getFundacion(dIndex).agregar(cartaOrigen);
                    return true;
                }
                return false;
            }

            if (dReserva) {
                if (tablero.getReserva(dIndex) == null) {
                    if (oReserva) {
                        tablero.setReserva(oIndex, null);
                    } else {
                        tablero.getTableau(oIndex).eliminarUltimo();
                    }
                    tablero.setReserva(dIndex, cartaOrigen);
                    return true;
                }
                return false;
            }

            CartaInglesa cartaDestinoTope = tablero.getTableau(dIndex).estaVacia() ? null : (CartaInglesa) tablero.getTableau(dIndex).obtener(tablero.getTableau(dIndex).getTamano() - 1);

            if (juegoEightOff.validarMovimientoTableau(cartaOrigen, cartaDestinoTope)) {
                if (oReserva) {
                    tablero.setReserva(oIndex, null);
                } else {
                    tablero.getTableau(oIndex).eliminarUltimo();
                }
                tablero.getTableau(dIndex).agregar(cartaOrigen);
                return true;
            }

        } catch (Exception e) {
            System.err.println("Error al procesar movimiento: " + e.getMessage());
        }

        return false;
    }

    private void refrescarVista() {
        Tablero tablero = juegoEightOff.getTablero();
        Scene scene = mainScreenView.getScene();

        MainScreen nuevaPantalla = new MainScreen(
                tablero.getTableaus(),
                tablero.getReservas(),
                tablero.getFundaciones()
        );

        this.mainScreenView = nuevaPantalla;
        if (scene != null) {
            scene.setRoot(nuevaPantalla);
        }
        inicializarListenersVista();
        inicializarBotonesControl();
    }

    private void limpiarSeleccion() {
        cartaSeleccionada = null;
        cartaUIPrevia = null;
        origenIndex = -1;
        esOrigenReserva = false;
    }

    public void reiniciarJuego() {
        if (juegoEightOff != null) {
            juegoEightOff.iniciarJuego();
            refrescarVista();
        }
    }

    public Tablero getTableroModel() {
        return juegoEightOff != null ? juegoEightOff.getTablero() : null;
    }
}