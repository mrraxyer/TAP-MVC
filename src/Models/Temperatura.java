package Models;

public final class Temperatura extends Conversion {
    private final double celsius;
    private final double fahrenheit;

    public Temperatura(double celsius) {
        this.celsius = celsius;
        this.fahrenheit = convertir(celsius);
    }

    @Override
    public double convertir(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }

    @Override
    public String obtenerMensajeConversion(double valorOriginal, double valorConvertido) {
        return String.format("%.2f grados celsius son %.2f grados fahrenheit", valorOriginal, valorConvertido);
    }

    public String obtenerMensajeConversion() {
        return obtenerMensajeConversion(celsius, fahrenheit);
    }

    public double getCelsius() {
        return celsius;
    }

    public double getFahrenheit() {
        return fahrenheit;
    }
}


