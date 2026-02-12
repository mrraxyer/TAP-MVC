package Controllers;

import Models.AniosBisiestos;
import Views.VistaConsola;

public class AniosBisiestosController {
    private final VistaConsola vista;

    public AniosBisiestosController(VistaConsola vista) {
        this.vista = vista;
    }

    public void iniciar() {
        // Solicitar año de inicio
        int anioInicio = vista.pedirDatoEntero("Ingresa el año de inicio: ");

        // Solicitar año de fin
        int anioFin = vista.pedirDatoEntero("Ingresa el año de fin: ");

        // Validar que el período sea válido
        if (anioInicio > anioFin) {
            vista.mostrarError("El año de inicio debe ser menor o igual al año de fin");
            return;
        }

        try {
            // Crear el modelo
            AniosBisiestos aniosBisiestos = new AniosBisiestos(anioInicio, anioFin);

            // Mostrar resultados
            vista.mostrarSeparador();
            vista.mostrarMensaje(aniosBisiestos.obtenerResumen());
            vista.mostrarSeparador();
            vista.mostrarMensaje(aniosBisiestos.obtenerDetalles());

        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }
}
