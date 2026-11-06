package com.schooltracker.practica4.View;

import com.schooltracker.practica4.Model.CartaInglesa;
import com.schooltracker.practica4.Model.Palo;
import javafx.event.EventHandler;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

public class CartaUI extends ImageView {

    private CartaInglesa carta;
    private boolean seleccionada = false;

    public CartaUI(CartaInglesa carta) {
        this.carta = carta;
        actualizarImagen();
        setFitWidth(80);
        setFitHeight(115);
        setPreserveRatio(true);
    }

    public void setOnCartaClicked(EventHandler<? super MouseEvent> eventHandler) {
        this.setOnMouseClicked(eventHandler);
    }

    public void aplicarEfectoGlow() {
        DropShadow glow = new DropShadow();
        glow.setColor(Color.GREEN);
        glow.setRadius(15);
        glow.setSpread(0.6);
        setEffect(glow);
        seleccionada = true;
    }

    public void aplicarEfectoHint() {
        DropShadow hintShadow = new DropShadow();
        hintShadow.setColor(Color.ORANGE);
        hintShadow.setRadius(15);
        hintShadow.setSpread(0.6);
        setEffect(hintShadow);

        PauseTransition pause = new PauseTransition(Duration.millis(1000));
        pause.setOnFinished(event -> setEffect(null));
        pause.play();
    }

    public void removerEfectoGlow() {
        setEffect(null);
        seleccionada = false;
    }

    public void actualizarImagen() {
        String nombreArchivo = obtenerNombreArchivo();
        cargarImagen(nombreArchivo);
    }

    private String obtenerNombreArchivo() {
        int valor = carta.getValor();
        Palo palo = carta.getPalo();
        String nombrePalo = convertirPalo(palo);

        if (valor >= 2 && valor <= 10) {
            return valor + "_of_" + nombrePalo + ".png";
        } else {
            switch (valor) {
                case 1:
                    return "ace_of_" + nombrePalo + ".png";
                case 11:
                    return "jack_of_" + nombrePalo + "2.png";
                case 12:
                    return "queen_of_" + nombrePalo + "2.png";
                case 13:
                    return "king_of_" + nombrePalo + "2.png";
                default:
                    return "card_back.png";
            }
        }
    }

    private String convertirPalo(Palo palo) {
        switch (palo) {
            case TREBOL: return "clubs";
            case DIAMANTE: return "diamonds";
            case CORAZON: return "hearts";
            case PICA: return "spades";
            default: return "";
        }
    }

    private void cargarImagen(String nombreArchivo) {
        try {
            String ruta = "/cartas/" + nombreArchivo;
            Image imagen = new Image(getClass().getResourceAsStream(ruta));
            if (imagen.isError()) {
                System.err.println("Advertencia: No se encontró la imagen en la ruta -> " + ruta);
            }
            setImage(imagen);
        } catch (Exception e) {
            System.err.println("Error al cargar el archivo de imagen: " + nombreArchivo);
        }
    }

    public CartaInglesa getCarta() {
        return carta;
    }

    public void setCarta(CartaInglesa carta) {
        this.carta = carta;
        actualizarImagen();
    }

    public boolean isSeleccionada() {
        return seleccionada;
    }

    public void mostrarErrorMovimiento() {
        DropShadow errorShadow = new DropShadow();
        errorShadow.setColor(Color.RED);
        errorShadow.setRadius(20);
        errorShadow.setSpread(0.8);
        setEffect(errorShadow);

        PauseTransition pause = new PauseTransition(Duration.millis(1000));
        pause.setOnFinished(event -> setEffect(null));
        pause.play();
    }
}