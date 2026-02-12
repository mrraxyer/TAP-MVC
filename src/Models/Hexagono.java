package Models;

public final class Hexagono extends Conversion {
    private final int lado;

    public Hexagono(int lado) {
        if (lado <= 0) {
            throw new IllegalArgumentException("El lado debe ser un número positivo");
        }
        this.lado = lado;
    }

    public String dibujarHexagono() {
        StringBuilder sb = new StringBuilder();
        int espacios = lado - 1;
        int asteriscos = lado;

        // Primera mitad (incluida línea media)
        for (int i = 0; i < lado; i++) {
            sb.append(" ".repeat(espacios)).append("*".repeat(asteriscos)).append("\n");
            espacios--;
            asteriscos += 2;
        }

        // Segunda mitad
        espacios = 1;
        asteriscos = lado + 2 * (lado - 1) - 2;
        for (int i = 0; i < lado - 1; i++) {
            sb.append(" ".repeat(espacios)).append("*".repeat(asteriscos)).append("\n");
            espacios++;
            asteriscos -= 2;
        }

        return sb.toString();
    }

    public String obtenerDimensiones() {
        return "Hexágono con lado: " + lado;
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

    // Getter
    public int getLado() {
        return lado;
    }
}
