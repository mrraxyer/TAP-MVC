package Models;

public final class AniosBisiestos extends Conversion {
    private final int anioInicio;
    private final int anioFin;
    private final int cantidadBisiestos;
    private final int[] aniosBisiestos;

    public AniosBisiestos(int anioInicio, int anioFin) {
        if (anioInicio > anioFin) {
            throw new IllegalArgumentException("El año de inicio debe ser menor o igual al año de fin");
        }

        this.anioInicio = anioInicio;
        this.anioFin = anioFin;

        // Contar y almacenar los años bisiestos
        java.util.List<Integer> lista = new java.util.ArrayList<>();
        for (int anio = anioInicio; anio <= anioFin; anio++) {
            if (esBisiesto(anio)) {
                lista.add(anio);
            }
        }

        this.cantidadBisiestos = lista.size();
        this.aniosBisiestos = new int[cantidadBisiestos];
        for (int i = 0; i < cantidadBisiestos; i++) {
            this.aniosBisiestos[i] = lista.get(i);
        }
    }

    private boolean esBisiesto(int anio) {
        if (anio % 400 == 0) {
            return true;  // Múltiplo de 400 bisiesto
        }
        if (anio % 100 == 0) {
            return false;  // Múltiplo de 100 (pero no 400) no bisiesto
        }
        return anio % 4 == 0;  // Múltiplo de 4 bisiesto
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
                sb.append(aniosBisiestos[i]);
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
}
