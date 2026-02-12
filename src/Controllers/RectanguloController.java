package Controllers;

import Models.RectanguloAsteriscos;
import Views.VistaConsola;

public class RectanguloController {
    private final VistaConsola vista;

    public RectanguloController(VistaConsola vista) {
        this.vista = vista;
    }

    public void iniciar() {
        vista.mostrarSeparador();
        vista.mostrarMensaje("DIBUJADOR DE RECTÁNGULO CON ASTERISCOS");
        vista.mostrarSeparador();

        // Solicitar la altura
        int altura = vista.pedirDatoEntero("Ingresa la altura del rectángulo: ");

        // Validar que la altura sea positiva
        if (altura <= 0) {
            vista.mostrarError("La altura debe ser un número positivo");
            return;
        }

        // Solicitar el ancho
        int ancho = vista.pedirDatoEntero("Ingresa el ancho del rectángulo: ");

        // Validar que el ancho sea positivo
        if (ancho <= 0) {
            vista.mostrarError("El ancho debe ser un número positivo");
            return;
        }

        try {
            // Crear el modelo
            RectanguloAsteriscos rectangulo = new RectanguloAsteriscos(altura, ancho);

            // Mostrar dimensiones
            vista.mostrarSeparador();
            vista.mostrarMensaje(rectangulo.obtenerDimensiones());
            vista.mostrarSeparador();

            // Mostrar el rectángulo dibujado
            vista.mostrarMensaje(rectangulo.dibujarRectangulo());
            vista.mostrarSeparador();

        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }
}
