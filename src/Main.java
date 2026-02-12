import Views.VistaConsola;
import Controllers.TemperaturaController;
import Controllers.DivisaController;

public class Main {
    static void main(String[] args) {
        // Crear la vista de consola
        VistaConsola vistaConsola = new VistaConsola();

        String[] opciones = {
            "Conversor de Temperatura",
            "Conversor de Divisas",
            "Salir"
        };

        int opcion;
        do {
            opcion = vistaConsola.mostrarMenu("MENÚ PRINCIPAL", opciones);

            switch (opcion) {
                case 1:
                    // Crear y usar el controlador de divisa
                    DivisaController divisaController = new DivisaController(vistaConsola);
                    divisaController.iniciar();
                    break;

                case 2:
                    // Crear y usar el controlador de temperatura
                    TemperaturaController temperaturaController = new TemperaturaController(vistaConsola);
                    temperaturaController.iniciar();
                    break;
                case 3:
                    vistaConsola.mostrarExito("Programa Finalizado");
                    break;
            }

            if (opcion != 3) {
                vistaConsola.pausa();
            }
        } while (opcion != 3);

        // Cerrar recursos
        vistaConsola.cerrar();
    }
}

