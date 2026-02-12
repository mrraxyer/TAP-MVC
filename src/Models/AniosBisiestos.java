package Models;

public final class AniosBisiestos extends Conversion {
    private final int anioInicio;
    private final int anioFin;
    private final int cantidadBisiestos;
    private final int[] anosBisiestos;

    public AniosBisiestos(int anioInicio, int anioFin) {
        if (anioInicio > anioFin) {
            throw new IllegalArgumentException("El año de inicio debe ser menor o igual al año de fin");
        }

        this.anioInicio = anioInicio;
        this.anioFin = anioFin;

        // Contar y almacenar los años bisiestos
        java.util.List<Integer> lista = new java.util.ArrayList<>();
        for (int ano = anioInicio; ano <= anioFin; ano++) {
            if (esBisiesto(ano)) {
                lista.add(ano);
            }
        }

        this.cantidadBisiestos = lista.size();
        this.anosBisiestos = new int[cantidadBisiestos];
        for (int i = 0; i < cantidadBisiestos; i++) {
            this.anosBisiestos[i] = lista.get(i);
        }
    }

    private boolean esBisiesto(int ano) {
        if (ano % 400 == 0) {
            return true;  // Múltiplo de 400 bisiesto
        }
        if (ano % 100 == 0) {
            return false;  // Múltiplo de 100 (pero no 400) no bisiesto
        }
        if (ano % 4 == 0) {
            return true;  // Múltiplo de 4 bisiesto
        }
        return false;  // No cumple ninguna condición no bisiesto
    }

    public String obtenerResumen() {
        return String.format(
                "Período: De %d a %d%n" +
                        "Cantidad de años bisiestos: %d",
                anioInicio, anioFin, cantidadBisiestos
        );
    }

    public String obtenerDetalles() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("AÑOS BISIESTOS DE %d A %d%n", anioInicio, anioFin));
        sb.append("=".repeat(40)).append("\n");

        if (cantidadBisiestos == 0) {
            sb.append("No hay años bisiestos en este período\n");
        } else {
            for (int i = 0; i < cantidadBisiestos; i++) {
                sb.append(anosBisiestos[i]);
                if ((i + 1) % 10 == 0) {  // 10 años por línea
                    sb.append("\n");
                } else if (i < cantidadBisiestos - 1) {
                    sb.append(", ");
                }
            }
            sb.append("\n");
        }

        sb.append("=".repeat(40)).append("\n");
        sb.append(String.format("Total de años bisiestos: %d\n", cantidadBisiestos));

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
    public int getanioInicio() {
        return anioInicio;
    }

    public int getanioFin() {
        return anioFin;
    }

    public int getCantidadBisiestos() {
        return cantidadBisiestos;
    }

    public int[] getAnosBisiestos() {
        return anosBisiestos;
    }
}
