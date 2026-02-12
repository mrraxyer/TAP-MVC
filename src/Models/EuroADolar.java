package Models;

public final class EuroADolar extends Divisa {
    private final double euros;
    private final double dolares;

    public EuroADolar(double euros) {
        this.euros = euros;
        this.dolares = convertir(euros);
    }

    @Override
    public double convertir(double euros) {
        return euros / RELACION_EURO_DOLAR;
    }

    @Override
    public String obtenerMensajeConversion(double valorOriginal, double valorConvertido) {
        return String.format("%.2f euros EUR son %.2f dólares USD", valorOriginal, valorConvertido);
    }

    public String obtenerMensajeConversion() {
        return obtenerMensajeConversion(euros, dolares);
    }

    // Getters
    public double getEuros() {
        return euros;
    }

    public double getDolares() {
        return dolares;
    }
}
