package Controllers;

import Models.EdadPersona;
import Views.VistaConsola;

import java.time.Year;

public class EdadPersonaController {
    private final VistaConsola vista;

    public EdadPersonaController(VistaConsola vista) {
        this.vista = vista;
    }

    public void iniciar() {
        vista.mostrarSeparador();
        vista.mostrarMensaje("CALCULADORA DE EDAD");
        vista.mostrarSeparador();

        // Obtener el año actual del sistema
        int anioActual = Year.now().getValue();
        vista.mostrarInfo("Año actual del sistema: " + anioActual);

        // Solicitar la edad actual
        int edadActual = vista.pedirDatoEntero("Ingresa tu edad actual: ");

        // Validar que la edad sea válida
        if (edadActual < 0 || edadActual > 150) {
            vista.mostrarError("La edad debe estar entre 0 y 150 años");
            return;
        }

        // Solicitar el año destino
        int anoDestino = vista.pedirDatoEntero("Ingresa el año en el que quieres calcular tu edad: ");

        // Validar que el año sea válido
        if (anoDestino < anioActual) {
            vista.mostrarError("El año destino debe ser igual o mayor al año actual");
            return;
        }

        // Crear el modelo
        EdadPersona edadPersona = new EdadPersona(edadActual, anioActual, anoDestino);

        // Mostrar resultados
        vista.mostrarSeparador();
        vista.mostrarMensaje(edadPersona.obtenerDetalles());
        vista.mostrarSeparador();
        vista.mostrarExito(edadPersona.obtenerMensajeEdad());
    }
}
