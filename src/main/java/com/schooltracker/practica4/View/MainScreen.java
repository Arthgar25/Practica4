package com.schooltracker.practica4.View;

import com.schooltracker.practica4.Model.CartaInglesa;
import com.schooltracker.practica4.Model.Mazo;
import javafx.geometry.Insets;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;

public class MainScreen extends BorderPane {

    private Mazo mazo;

    public MainScreen() {
        // Inicializamos el mazo (que ya incluye mezcla en tu modelo)
        this.mazo = new Mazo();

        // Aplicamos un estilo opcional para simular el fondo verde de fieltro del juego
        setStyle("-fx-background-color: #0b6623;");

        // Construir las zonas de la interfaz
        inicializarZonas();
    }

    private void inicializarZonas() {
        // 1. ZONA SUPERIOR (Top): Aquí irán después los 8 espacios de reserva
        // Por ahora lo dejamos como un contenedor vacío o con un margen
        FlowPane topPanel = new FlowPane();
        topPanel.setPadding(new Insets(15));
        setTop(topPanel);

        // 2. ZONA DERECHA (Right): Aquí irán los 4 espacios de las foundations
        FlowPane rightPanel = new FlowPane();
        rightPanel.setPadding(new Insets(15));
        setRight(rightPanel);

        // 3. ZONA CENTRAL (Center): Llenaremos esta sección con las cartas barajeadas
        FlowPane centerPanel = new FlowPane();
        centerPanel.setHgap(10); // Espacio horizontal entre cartas
        centerPanel.setVgap(10); // Espacio vertical entre filas
        centerPanel.setPadding(new Insets(20));

        // Extraemos todas las cartas del mazo y las convertimos en componentes visuales CartaUI
        CartaInglesa cartaActual = mazo.obtenerUnaCarta();
        while (cartaActual != null) {
            // Aseguramos que la carta esté boca arriba para que se vea en este ejemplo
            cartaActual.makeFaceUp();

            // Creamos su representación gráfica usando la clase CartaUI que hicimos antes
            CartaUI cartaUI = new CartaUI(cartaActual);

            // Añadimos la carta visual al panel central
            centerPanel.getChildren().add(cartaUI);

            cartaActual = mazo.obtenerUnaCarta();
        }

        // Asignamos el panel central al BorderPane
        setCenter(centerPanel);
    }
}