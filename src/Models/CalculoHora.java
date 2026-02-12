package Models;

public final class CalculoHora extends Conversion {
    private final int horaActual;
    private final int horasASumar;
    private final int horaFinal;

    public CalculoHora(int horaActual, int horasASumar) {
        // Validar rangos
        if (horaActual < 1 || horaActual > 12) {
            throw new IllegalArgumentException("La hora debe estar entre 1 y 12");
        }
        if (horasASumar < 0) {
            throw new IllegalArgumentException("Las horas a sumar deben ser no negativas");
        }

        this.horaActual = horaActual;
        this.horasASumar = horasASumar;

        // Calcular la hora final usando módulo 12
        int resultado = ((horaActual - 1 + horasASumar) % 12) + 1;
        this.horaFinal = resultado;
    }

    public String obtenerResultado() {
        return String.format(
                "Hora actual: %d%n" +
                        "Cantidad de horas: %d%n" +
                        "En %d horas, el reloj marcará las %d",
                horaActual, horasASumar, horasASumar, horaFinal
        );
    }

    @Override
    public double convertir(double valor) {
        return valor;
    }

    @Override
    public String obtenerMensajeConversion(double valorOriginal, double valorConvertido) {
        return "";
    }

    // Getters
    public int getHoraActual() {
        return horaActual;
    }

    public int getHorasASumar() {
        return horasASumar;
    }

    public int getHoraFinal() {
        return horaFinal;
    }
}
