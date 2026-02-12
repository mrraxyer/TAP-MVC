package Models;

public final class ComparadorPalabras extends Conversion {
    private final String palabra1;
    private final String palabra2;
    private final int longitud1;
    private final int longitud2;
    private final String palabraMasLarga;
    private final int diferencia;

    public ComparadorPalabras(String palabra1, String palabra2) {
        this.palabra1 = palabra1.trim();
        this.palabra2 = palabra2.trim();
        this.longitud1 = this.palabra1.length();
        this.longitud2 = this.palabra2.length();

        // Determinar cuál es la más larga y la diferencia
        if (longitud1 > longitud2) {
            this.palabraMasLarga = this.palabra1;
            this.diferencia = longitud1 - longitud2;
        } else if (longitud2 > longitud1) {
            this.palabraMasLarga = this.palabra2;
            this.diferencia = longitud2 - longitud1;
        } else {
            this.palabraMasLarga = null;  // Tienen la misma longitud
            this.diferencia = 0;
        }
    }

    public String obtenerResultado() {
        StringBuilder sb = new StringBuilder();

        sb.append(String.format("Palabra 1: %s (%d letras)%n", palabra1, longitud1));
        sb.append(String.format("Palabra 2: %s (%d letras)%n", palabra2, longitud2));
        sb.append("\n");

        if (palabraMasLarga == null) {
            sb.append("Las dos palabras tienen el mismo largo");
        } else {
            sb.append(String.format("La palabra \"%s\" es la más larga%n", palabraMasLarga));
            sb.append(String.format("Tiene %d letra(s) más que la otra", diferencia));
        }

        return sb.toString();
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
    public String getPalabra1() {
        return palabra1;
    }

    public String getPalabra2() {
        return palabra2;
    }

    public int getLongitud1() {
        return longitud1;
    }

    public int getLongitud2() {
        return longitud2;
    }

    public String getPalabraMasLarga() {
        return palabraMasLarga;
    }

    public int getDiferencia() {
        return diferencia;
    }

    public boolean sonIguales() {
        return diferencia == 0;
    }
}
