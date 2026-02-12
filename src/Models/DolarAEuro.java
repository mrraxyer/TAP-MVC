package Models;

public final class DolarAEuro extends Divisa {
    private final double dolares;
    private final double euros;

    public DolarAEuro(double dolares) {
        this.dolares = dolares;
        this.euros = convertir(dolares);
    }

    @Override
    public double convertir(double dolares) {
        return dolares * RELACION_EURO_DOLAR;
    }

    @Override
    public String obtenerMensajeConversion(double valorOriginal, double valorConvertido) {
        return String.format("%.2f USD son %.2f EUR", valorOriginal, valorConvertido);
    }

    public String obtenerMensajeConversion() {
        return obtenerMensajeConversion(dolares, euros);
    }

    // Getters
    public double getDolares() {
        return dolares;
    }

    public double getEuros() {
        return euros;
    }
}
