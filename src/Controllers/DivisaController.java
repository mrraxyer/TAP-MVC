package Controllers;

import Views.VistaConsola;
import Models.Conversion;
import Models.DolarAEuro;
import Models.EuroADolar;

public class DivisaController {
    private final VistaConsola vista;

    public DivisaController(VistaConsola vista) {
        this.vista = vista;
    }

    public void iniciar() {
        String[] opciones = {
            "Convertir dólares a euros",
            "Convertir euros a dólares",
            "Salir"
        };

        int opcion;
        do {
            opcion = vista.mostrarMenu("CONVERSOR DE DIVISAS", opciones);

            switch (opcion) {
                case 1:
                    convertirDolaresAEuros();
                    break;
                case 2:
                    convertirEuroADolares();
                    break;
                case 3:
                    vista.mostrarExito("Programa Finalizado");
                    break;
            }

            if (opcion != 3) {
                vista.pausa();
            }
        } while (opcion != 3);
    }

    private void convertirDolaresAEuros() {
        double dolares = vista.pedirDato("Ingresa la cantidad en USD: $");

        // Crear el modelo de conversión
        Conversion conversion = new DolarAEuro(dolares);

        // Procesar y mostrar resultado
        double euros = conversion.convertir(dolares);
        String mensaje = conversion.obtenerMensajeConversion(dolares, euros);

        vista.mostrarSeparador();
        vista.mostrarMensaje(mensaje);
        vista.mostrarSeparador();
    }

    private void convertirEuroADolares() {
        double euros = vista.pedirDato("Ingresa la cantidad en EUR: €");

        // Crear el modelo de conversión
        Conversion conversion = new EuroADolar(euros);

        // Procesar y mostrar resultado
        double dolares = conversion.convertir(euros);
        String mensaje = conversion.obtenerMensajeConversion(euros, dolares);

        vista.mostrarSeparador();
        vista.mostrarMensaje(mensaje);
        vista.mostrarSeparador();
    }
}


