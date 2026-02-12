package Controllers;

import Models.DesgloseDinero;
import Views.VistaConsola;

/**
 * Controlador que maneja el desglose de dinero en billetes y monedas
 * Calcula el mínimo de billetes y monedas necesarios
 */
public class DesgloseController {
    private final VistaConsola vista;

    /**
     * Constructor que recibe la vista
     *
     * @param vista la vista para mostrar mensajes al usuario
     */
    public DesgloseController(VistaConsola vista) {
        this.vista = vista;
    }

    /**
     * Inicia el proceso de desglose de dinero
     */
    public void iniciar() {
        vista.mostrarSeparador();
        vista.mostrarMensaje("DESGLOSADOR DE DINERO");
        vista.mostrarSeparador();
        vista.mostrarInfo("Denominaciones disponibles: $100, $50, $20, $10, $5, $0.50, $1");
        vista.mostrarInfo("Cantidad máxima: $4,499.99");
        vista.mostrarSeparador();

        // Solicitar la cantidad
        double cantidad = vista.pedirDato("Ingresa la cantidad a desglosar: $");

        // Validar que la cantidad sea válida
        if (cantidad < 0) {
            vista.mostrarError("La cantidad debe ser positiva");
            return;
        }

        if (cantidad >= 4500) {
            vista.mostrarError("La cantidad debe ser menor a $4,500.00");
            return;
        }

        try {
            // Crear el modelo
            DesgloseDinero desglose = new DesgloseDinero(cantidad);

            // Mostrar resultados
            vista.mostrarSeparador();
            vista.mostrarMensaje(desglose.obtenerDesglose());
            vista.mostrarSeparador();

        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }
}
