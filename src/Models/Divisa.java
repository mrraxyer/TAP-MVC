package Models;

public abstract class Divisa extends Conversion {
    protected static final double RELACION_EURO_DOLAR = 0.92; // 1 dólar = 0.92 euros

    @Override
    public abstract double convertir(double valor);

    @Override
    public abstract String obtenerMensajeConversion(double valorOriginal, double valorConvertido);
}
