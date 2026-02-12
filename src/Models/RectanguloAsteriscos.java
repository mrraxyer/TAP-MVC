package Models;

public final class RectanguloAsteriscos extends Conversion {
    private final int altura;
    private final int ancho;

    public RectanguloAsteriscos(int altura, int ancho) {
        if (altura <= 0 || ancho <= 0) {
            throw new IllegalArgumentException("La altura y ancho deben ser positivos");
        }
        this.altura = altura;
        this.ancho = ancho;
    }

    public String dibujarRectangulo() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < altura; i++) {
            sb.append("*".repeat(Math.max(0, ancho)));
            sb.append("\n");
        }

        return sb.toString();
    }

    public String obtenerDimensiones() {
        return String.format("Altura: %d%nAncho: %d", altura, ancho);
    }

    @Override
    public double convertir(double valor) {
        return valor;
    }

    @Override
    public String obtenerMensajeConversion(double valorOriginal, double valorConvertido) {
        return "";
    }
}
