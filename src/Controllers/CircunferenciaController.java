package Controllers;

import Views.VistaConsola;
import Models.Circunferencia;

public class CircunferenciaController {
    private final VistaConsola vista;

    public CircunferenciaController(VistaConsola vista) {
        this.vista = vista;
    }

    public void iniciar() {
        vista.mostrarSeparador();
        vista.mostrarMensaje("CALCULADORA DE CIRCUNFERENCIA");
        vista.mostrarSeparador();

        // Solicitar el radio
        double radio = vista.pedirDato("Ingresa el radio de la circunferencia: ");

        // Validar que el radio sea positivo
        if (radio <= 0) {
            vista.mostrarError("El radio debe ser un número positivo");
            return;
        }

        // Crear el modelo
        Circunferencia circunferencia = new Circunferencia(radio);

        // Mostrar resultados
        vista.mostrarSeparador();
        vista.mostrarMensaje(circunferencia.obtenerMensajeGeometria());
        vista.mostrarSeparador();
    }
}
