package Controllers;

import Models.CalculoRango;
import Views.VistaConsola;

public class CalculoRangoController {
    private final VistaConsola vista;

    public CalculoRangoController(VistaConsola vista) {
        this.vista = vista;
    }

    public void iniciar() {
        vista.mostrarSeparador();
        vista.mostrarMensaje("CALCULADOR DE RANGO");
        vista.mostrarSeparador();
        vista.mostrarInfo("El rango es la diferencia entre el valor máximo y mínimo");
        vista.mostrarSeparador();

        // Solicitar la cantidad de datos
        int cantidad = vista.pedirDatoEntero("Cuántos valores ingresará? ");

        // Validar que la cantidad sea positiva
        if (cantidad <= 0) {
            vista.mostrarError("Debe ingresar al menos un valor");
            return;
        }

        // Array para almacenar los datos
        double[] datos = new double[cantidad];

        // Solicitar cada dato
        for (int i = 0; i < cantidad; i++) {
            datos[i] = vista.pedirDato("Valor " + (i + 1) + ": ");
        }

        try {
            // Crear el modelo
            CalculoRango calculoRango = new CalculoRango(datos);

            // Mostrar resultados
            vista.mostrarSeparador();
            vista.mostrarMensaje(calculoRango.obtenerResultado());
            vista.mostrarSeparador();

        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }
}
