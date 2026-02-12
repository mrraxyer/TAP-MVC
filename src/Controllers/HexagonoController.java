package Controllers;

import Models.Hexagono;
import Views.VistaConsola;

public class HexagonoController {
    private final VistaConsola vista;

    public HexagonoController(VistaConsola vista) {
        this.vista = vista;
    }

    public void iniciar() {
        vista.mostrarSeparador();
        vista.mostrarMensaje("DIBUJADOR DE HEXÁGONO CON ASTERISCOS");
        vista.mostrarSeparador();

        // Solicitar el lado
        int lado = vista.pedirDatoEntero("Ingresa el lado del hexágono: ");

        // Validar que el lado sea positivo
        if (lado <= 0) {
            vista.mostrarError("El lado debe ser un número positivo");
            return;
        }

        try {
            // Crear el modelo
            Hexagono hexagono = new Hexagono(lado);

            // Mostrar dimensiones
            vista.mostrarSeparador();
            vista.mostrarMensaje(hexagono.obtenerDimensiones());
            vista.mostrarSeparador();

            // Mostrar el hexágono dibujado
            vista.mostrarMensaje(hexagono.dibujarHexagono());
            vista.mostrarSeparador();

        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }
}
