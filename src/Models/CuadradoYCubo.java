package Models;

public final class CuadradoYCubo extends Conversion {
    private final int numeroInicial;
    private final int[] numeros;
    private final int[] cuadrados;
    private final int[] cubos;

    public CuadradoYCubo(int numeroInicial) {
        this.numeroInicial = numeroInicial;
        this.numeros = new int[5];
        this.cuadrados = new int[5];
        this.cubos = new int[5];

        // Calcular cuadrado y cubo para los 5 números siguientes
        for (int i = 0; i < 5; i++) {
            int numero = numeroInicial + i + 1;
            numeros[i] = numero;
            cuadrados[i] = numero * numero;
            cubos[i] = numero * numero * numero;
        }
    }

    public String obtenerTabla() {
        StringBuilder tabla = new StringBuilder();

        // Encabezado
        tabla.append(String.format("%10s %12s %8s%n", "Numero", "Cuadrado", "Cubo"));
        tabla.append(String.format("%10s %12s %8s%n", "----------", "------------", "------"));

        // Filas de datos
        for (int i = 0; i < 5; i++) {
            tabla.append(String.format("%10d %12d %8d%n", numeros[i], cuadrados[i], cubos[i]));
        }

        return tabla.toString();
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
    public int getNumeroInicial() {
        return numeroInicial;
    }

    public int[] getNumeros() {
        return numeros;
    }

    public int[] getCuadrados() {
        return cuadrados;
    }

    public int[] getCubos() {
        return cubos;
    }
}
