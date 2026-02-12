package Controllers;

import Models.MaquinaAlimentos;
import Views.VistaConsola;

import java.util.ArrayList;
import java.util.List;

public class MaquinaAlimentosController {
    private final VistaConsola vista;

    public MaquinaAlimentosController(VistaConsola vista) {
        this.vista = vista;
    }

    public void iniciar() {
        vista.mostrarSeparador();
        vista.mostrarMensaje("MÁQUINA DE ALIMENTOS");
        vista.mostrarSeparador();
        vista.mostrarInfo("Productos disponibles:");
        vista.mostrarInfo("  A - $270");
        vista.mostrarInfo("  B - $340");
        vista.mostrarInfo("  C - $390");
        vista.mostrarInfo("Monedas aceptadas: $10, $50, $100");
        vista.mostrarSeparador();

        // Solicitar el producto
        String productoStr = vista.pedirTexto("Elige producto (A/B/C): ");

        if (productoStr.trim().isEmpty()) {
            vista.mostrarError("Debes elegir un producto");
            return;
        }

        char producto = Character.toUpperCase(productoStr.trim().charAt(0));

        if (producto != 'A' && producto != 'B' && producto != 'C') {
            vista.mostrarError("Producto inválido. Debe ser A, B o C");
            return;
        }

        // Solicitar las monedas
        List<Integer> monedas = solicitarMonedas();

        if (monedas.isEmpty()) {
            vista.mostrarError("Debes ingresar al menos una moneda");
            return;
        }

        try {
            // Convertir lista a array
            int[] monedasArray = monedas.stream().mapToInt(Integer::intValue).toArray();

            // Crear el modelo
            MaquinaAlimentos maquina = new MaquinaAlimentos(producto, monedasArray);

            // Mostrar resultados
            vista.mostrarSeparador();
            vista.mostrarMensaje("\nINFORMACIÓN DE LA TRANSACCIÓN");
            vista.mostrarSeparador();
            vista.mostrarMensaje(maquina.obtenerResultado());
            vista.mostrarSeparador();
            vista.mostrarExito("Transacción completada exitosamente");

        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    private List<Integer> solicitarMonedas() {
        List<Integer> monedas = new ArrayList<>();
        int contador = 1;

        vista.mostrarMensaje("Ingresa monedas ($10, $50, $100). Escribe 0 para terminar:\n");

        while (true) {
            int moneda = vista.pedirDatoEntero("Moneda " + contador + ": ");

            // Si ingresa 0, intenta terminar
            if (moneda == 0) {
                // Validar que haya ingresado al menos una moneda
                if (monedas.isEmpty()) {
                    vista.mostrarError("Debes ingresar al menos una moneda. Intenta de nuevo.\n");
                    continue;
                }
                // Terminar de pedir monedas
                break;
            }

            // Validar que sea una moneda válida (10, 50 o 100)
            if (moneda == 10 || moneda == 50 || moneda == 100) {
                // Moneda válida, agregar y pasar a la siguiente
                monedas.add(moneda);
                contador++;
            } else {
                // Moneda inválida, mostrar error y pedir de nuevo
                vista.mostrarError("Moneda no válida ($" + moneda + "). Solo acepto $10, $50 o $100.\n");
            }
        }

        return monedas;
    }
}
