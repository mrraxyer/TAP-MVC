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
                "Calculadora de Años Bisiestos",
                "Comparador de Palabras",
                "Dibujador de Rectángulo",
                "Dibujador de Hexágono",
                "Calculador de Hora en Reloj",
                "Calculador de Rango",
                "Máquina de Alimentos",
                "Salir"
        };

        int opcion;
        do {
            opcion = vistaConsola.mostrarMenu("MENÚ PRINCIPAL", opciones);

            switch (opcion) {
                case 1:
                    new TemperaturaController(vistaConsola).iniciar();
                    break;
                case 2:
                    new DivisaController(vistaConsola).iniciar();
                    break;
                case 3:
                    new CircunferenciaController(vistaConsola).iniciar();
                    break;
                case 4:
                    new EdadPersonaController(vistaConsola).iniciar();
                    break;
                case 5:
                    new DesgloseController(vistaConsola).iniciar();
                    break;
                case 6:
                    new CuadradoYCuboController(vistaConsola).iniciar();
                    break;
                case 7:
                    new AniosBisiestosController(vistaConsola).iniciar();
                    break;
                case 8:
                    new ComparadorPalabrasController(vistaConsola).iniciar();
                    break;
                case 9:
                    new RectanguloController(vistaConsola).iniciar();
                    break;
                case 10:
                    new HexagonoController(vistaConsola).iniciar();
                    break;
                case 11:
                    new CalculoHoraController(vistaConsola).iniciar();
                    break;
                case 12:
                    new CalculoRangoController(vistaConsola).iniciar();
                    break;
                case 13:
                    new MaquinaAlimentosController(vistaConsola).iniciar();
                    break;
                case 14:
                    vistaConsola.mostrarExito("Programa Finalizado");
                    break;
            }

            if (opcion != 14) {
                vistaConsola.pausa();
            }
        } while (opcion != 14);

        // Cerrar recursos
        vistaConsola.cerrar();
    }
}





