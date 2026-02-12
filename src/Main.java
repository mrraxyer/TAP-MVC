import Controllers.*;
import Views.VistaConsola;

public class Main {
    static void main(String[] args) {
        // Crear la vista de consola
        VistaConsola vistaConsola = new VistaConsola();

        String[] opciones = {
                "Conversor de Temperatura",
                "Conversor de Divisas",
                "Calculadora de Circunferencia",
                "Calculadora de Edad",
                "Desglosador de Dinero",
                "Tabla de Cuadrados y Cubos",
                "Salir"
        };

        int opcion;
        do {
            opcion = vistaConsola.mostrarMenu("MENÚ PRINCIPAL", opciones);

            switch (opcion) {
                case 1:
                    // Crear y usar el controlador de temperatura
                    TemperaturaController temperaturaController = new TemperaturaController(vistaConsola);
                    temperaturaController.iniciar();
                    break;

                case 2:
                    // Crear y usar el controlador de divisa
                    DivisaController divisaController = new DivisaController(vistaConsola);
                    divisaController.iniciar();
                    break;

                case 3:
                    // Crear y usar el controlador de circunferencia
                    CircunferenciaController circunferenciaController = new CircunferenciaController(vistaConsola);
                    circunferenciaController.iniciar();
                    break;

                case 4:
                    // Crear y usar el controlador de edad
                    EdadPersonaController edadPersonaController = new EdadPersonaController(vistaConsola);
                    edadPersonaController.iniciar();
                    break;

                case 5:
                    // Crear y usar el controlador de desglose
                    DesgloseController desgloseController = new DesgloseController(vistaConsola);
                    desgloseController.iniciar();
                    break;

                case 6:
                    // Crear y usar el controlador de cuadrado y cubo
                    CuadradoYCuboController cuadradoYCuboController = new CuadradoYCuboController(vistaConsola);
                    cuadradoYCuboController.iniciar();
                    break;

                case 7:
                    vistaConsola.mostrarExito("Programa Finalizado");
                    break;
            }

            if (opcion != 7) {
                vistaConsola.pausa();
            }
        } while (opcion != 7);

        // Cerrar recursos
        vistaConsola.cerrar();
    }
}



