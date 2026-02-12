package Controllers;

import Models.CuadradoYCubo;
import Views.VistaConsola;

public class CuadradoYCuboController {
    private final VistaConsola vista;

    public CuadradoYCuboController(VistaConsola vista) {
        this.vista = vista;
    }

    public void iniciar() {
        vista.mostrarSeparador();
        vista.mostrarMensaje("TABLA DE CUADRADOS Y CUBOS");
        vista.mostrarSeparador();

        // Solicitar el número inicial
        int numero = vista.pedirDatoEntero("Ingresa un número entero: ");

        // Crear el modelo
        CuadradoYCubo calculos = new CuadradoYCubo(numero);

        // Mostrar la tabla
        vista.mostrarSeparador();
        vista.mostrarMensaje("Los 5 números siguientes a " + numero + ":");
        vista.mostrarSeparador();
        vista.mostrarMensaje(calculos.obtenerTabla());
        vista.mostrarSeparador();
    }
}
