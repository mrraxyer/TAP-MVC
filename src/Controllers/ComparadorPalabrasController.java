package Controllers;

import Models.ComparadorPalabras;
import Views.VistaConsola;

public class ComparadorPalabrasController {
    private final VistaConsola vista;

    public ComparadorPalabrasController(VistaConsola vista) {
        this.vista = vista;
    }

    public void iniciar() {
        vista.mostrarSeparador();
        vista.mostrarMensaje("COMPARADOR DE PALABRAS");
        vista.mostrarSeparador();

        // Solicitar la primera palabra (con reintentos)
        String palabra1 = "";
        while (palabra1.isEmpty()) {
            palabra1 = vista.pedirTexto("Ingresa la primera palabra: ");
            if (palabra1.trim().isEmpty()) {
                vista.mostrarError("La palabra no puede estar vacía. Intenta de nuevo.");
            }
        }

        // Solicitar la segunda palabra (con reintentos)
        String palabra2 = "";
        while (palabra2.isEmpty()) {
            palabra2 = vista.pedirTexto("Ingresa la segunda palabra: ");
            if (palabra2.trim().isEmpty()) {
                vista.mostrarError("La palabra no puede estar vacía. Intenta de nuevo.");
            }
        }

        // Crear el modelo
        ComparadorPalabras comparador = new ComparadorPalabras(palabra1, palabra2);

        // Mostrar resultados
        vista.mostrarSeparador();
        vista.mostrarMensaje(comparador.obtenerResultado());
        vista.mostrarSeparador();
    }
}
