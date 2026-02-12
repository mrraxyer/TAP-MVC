package Models;

import java.time.Year;

/**
 * Clase que calcula la edad de una persona en un año específico
 * Implementa la clase abstracta Conversion
 */
public final class EdadPersona extends Conversion {
    private final int edadActual;
    private final int anoActual;
    private final int anoDestino;
    private final int edadDestino;

    /**
     * Constructor que recibe la edad actual, año actual y año destino
     * @param edadActual la edad actual de la persona
     * @param anoActual el año actual
     * @param anoDestino el año en el que se quiere calcular la edad
     */
    public EdadPersona(int edadActual, int anoActual, int anoDestino) {
        this.edadActual = edadActual;
        this.anoActual = anoActual;
        this.anoDestino = anoDestino;
        this.edadDestino = calcularEdadDestino();
    }

    /**
     * Calcula la edad en el año destino
     * Fórmula: edadDestino = edadActual + (anoDestino - anoActual)
     * @return la edad que tendrá en el año destino
     */
    private int calcularEdadDestino() {
        return edadActual + (anoDestino - anoActual);
    }

    /**
     * Método no utilizado (heredado de Conversion)
     */
    @Override
    public double convertir(double valor) {
        return valor;
    }

    /**
     * Método no utilizado (heredado de Conversion)
     */
    @Override
    public String obtenerMensajeConversion(double valorOriginal, double valorConvertido) {
        return "";
    }

    /**
     * Obtiene un mensaje formateado con el cálculo de edad
     * @return mensaje con la edad en el año destino
     */
    public String obtenerMensajeEdad() {
        return String.format("En el año %d, la persona tendrá %d años de edad",
                           anoDestino, edadDestino);
    }

    /**
     * Obtiene un mensaje detallado con toda la información
     * @return mensaje detallado
     */
    public String obtenerDetalles() {
        return String.format(
            "Año actual: %d%n" +
            "Edad actual: %d años%n" +
            "Año destino: %d%n" +
            "Edad en %d: %d años",
            anoActual, edadActual, anoDestino, anoDestino, edadDestino
        );
    }

    // Getters
    public int getEdadActual() {
        return edadActual;
    }

    public int getAnoActual() {
        return anoActual;
    }

    public int getAnoDestino() {
        return anoDestino;
    }

    public int getEdadDestino() {
        return edadDestino;
    }
}
