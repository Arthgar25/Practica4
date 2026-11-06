package com.schooltracker.practica4.View;

import com.schooltracker.practica4.Model.CartaInglesa;
import com.schooltracker.practica4.Model.Palo;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class CartaUI extends ImageView {

    private CartaInglesa carta;

    public CartaUI(CartaInglesa carta) {
        this.carta = carta;
        actualizarImagen();
        setFitWidth(80);
        setFitHeight(115);
        setPreserveRatio(true);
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
                case 14:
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
}