package Models;

import java.util.Arrays;

public final class CalculoRango extends Conversion {
    private final double[] datos;
    private final double valorMinimo;
    private final double valorMaximo;
    private final double rango;

    public CalculoRango(double[] datos) {
        if (datos == null || datos.length == 0) {
            throw new IllegalArgumentException("Debe ingresar al menos un dato");
        }

        this.datos = datos;
        this.valorMinimo = calcularMinimo();
        this.valorMaximo = calcularMaximo();
        this.rango = valorMaximo - valorMinimo;
    }

    private double calcularMinimo() {
        return Arrays.stream(datos).min().orElse(0);
    }

    private double calcularMaximo() {
        return Arrays.stream(datos).max().orElse(0);
    }

    public String obtenerResultado() {
        StringBuilder sb = new StringBuilder();

        sb.append(String.format("Cantidad de valores ingresados: %d%n", datos.length));
        sb.append("\nValores ingresados:%n");

        for (int i = 0; i < datos.length; i++) {
            sb.append(String.format("Valor %d: %.2f%n", i + 1, datos[i]));
        }

        sb.append(String.format("%nValor mínimo: %.2f%n", valorMinimo));
        sb.append(String.format("Valor máximo: %.2f%n", valorMaximo));
        sb.append(String.format("El rango es: %.2f", rango));

        return sb.toString();
    }

    public double getRangoValor() {
        return rango;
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
    public double[] getDatos() {
        return datos;
    }

    public double getValorMinimo() {
        return valorMinimo;
    }

    public double getValorMaximo() {
        return valorMaximo;
    }

    public double getRango() {
        return rango;
    }
}
