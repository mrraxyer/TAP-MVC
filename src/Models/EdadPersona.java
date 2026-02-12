package Models;

public final class EdadPersona extends Conversion {
    private final int edadActual;
    private final int anoActual;
    private final int anoDestino;
    private final int edadDestino;

    public EdadPersona(int edadActual, int anoActual, int anoDestino) {
        this.edadActual = edadActual;
        this.anoActual = anoActual;
        this.anoDestino = anoDestino;
        this.edadDestino = calcularEdadDestino();
    }

    private int calcularEdadDestino() {
        return edadActual + (anoDestino - anoActual);
    }

    @Override
    public double convertir(double valor) {
        return valor;
    }

    @Override
    public String obtenerMensajeConversion(double valorOriginal, double valorConvertido) {
        return "";
    }

    /**
     * Obtiene un mensaje formateado con el cálculo de edad
     *
     * @return mensaje con la edad en el año destino
     */
    public String obtenerMensajeEdad() {
        return String.format("En el año %d, la persona tendrá %d años de edad",
                anoDestino, edadDestino);
    }

    public String obtenerDetalles() {
        return String.format(
                "Año actual: %d%n" +
                        "Edad actual: %d años%n" +
                        "Año destino: %d%n" +
                        "Edad en %d: %d años",
                anoActual, edadActual, anoDestino, anoDestino, edadDestino
        );
    }
}
