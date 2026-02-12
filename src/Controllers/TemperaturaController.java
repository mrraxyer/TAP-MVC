package Controllers;

import Views.VistaConsola;
import Models.Conversion;
import Models.Temperatura;

public class TemperaturaController {
    private final VistaConsola vista;

    public TemperaturaController(VistaConsola vista) {
        this.vista = vista;
    }

    public void iniciar() {
        // Solicitar la temperatura en Celsius
        double celsius = vista.pedirDato("Ingresa la temperatura en grados Celsius: ");

        // Crear el modelo
        Conversion temperatura = new Temperatura(celsius);

        // Procesar y mostrar el resultado
        procesarConversion(temperatura, celsius);
    }

    private void procesarConversion(Conversion conversion, double valorOriginal) {
        double valorConvertido = conversion.convertir(valorOriginal);
        String mensaje = conversion.obtenerMensajeConversion(valorOriginal, valorConvertido);
        vista.mostrarMensaje(mensaje);
    }
}


