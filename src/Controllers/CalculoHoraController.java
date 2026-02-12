package Controllers;

import Models.CalculoHora;
import Views.VistaConsola;

public class CalculoHoraController {
    private final VistaConsola vista;

    public CalculoHoraController(VistaConsola vista) {
        this.vista = vista;
    }

    public void iniciar() {
        vista.mostrarSeparador();
        vista.mostrarMensaje("CALCULADOR DE HORA EN EL RELOJ");
        vista.mostrarSeparador();

        // Solicitar la hora actual
        int horaActual = vista.pedirDatoEntero("Ingresa la hora actual (1-12): ");

        // Validar que la hora esté en rango válido
        if (horaActual < 1 || horaActual > 12) {
            vista.mostrarError("La hora debe estar entre 1 y 12");
            return;
        }

        // Solicitar las horas a sumar
        int horasASumar = vista.pedirDatoEntero("Ingresa la cantidad de horas a sumar: ");

        // Validar que las horas sean no negativas
        if (horasASumar < 0) {
            vista.mostrarError("Las horas a sumar deben ser no negativas");
            return;
        }

        try {
            // Crear el modelo
            CalculoHora calculoHora = new CalculoHora(horaActual, horasASumar);

            // Mostrar resultados
            vista.mostrarSeparador();
            vista.mostrarMensaje(calculoHora.obtenerResultado());
            vista.mostrarSeparador();

        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }
}
