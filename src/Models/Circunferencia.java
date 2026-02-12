package Models;

public final class Circunferencia extends Geometria {
    private final double radio;
    private final double longitud;
    private final double area;

    public Circunferencia(double radio) {
        this.radio = radio;
        this.longitud = calcularPerimetro();
        this.area = calcularArea();
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double convertir(double valor) {
        return valor;
    }

    @Override
    public String obtenerMensajeConversion(double valorOriginal, double valorConvertido) {
        return "";
    }

    public String obtenerMensajeGeometria() {
        return String.format("Radio: %.2f%n" +
                           "Longitud de la circunferencia: %.2f%n" +
                           "Área incluida dentro: %.2f",
                           radio, longitud, area);
    }

    // Getters
    public double getRadio() {
        return radio;
    }

    public double getLongitud() {
        return longitud;
    }

    public double getArea() {
        return area;
    }
}
