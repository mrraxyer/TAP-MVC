package Models;

import java.util.ArrayList;
import java.util.List;

public final class MaquinaAlimentos extends Conversion {
    private final char producto;
    private final int precioProduto;
    private final int totalIngresado;
    private final int vuelto;
    private final List<Integer> monedasVuelto;

    // Precios de productos
    private static final int PRECIO_A = 270;
    private static final int PRECIO_B = 340;
    private static final int PRECIO_C = 390;

    public MaquinaAlimentos(char producto, int[] monedas) {
        if (producto != 'A' && producto != 'B' && producto != 'C') {
            throw new IllegalArgumentException("Producto inválido. Debe ser A, B o C");
        }

        this.producto = Character.toUpperCase(producto);
        this.precioProduto = obtenerPrecio(this.producto);
        this.totalIngresado = calcularTotal(monedas);

        if (totalIngresado < precioProduto) {
            throw new IllegalArgumentException(
                    String.format("Dinero insuficiente. Ingresó $%d, se requiere $%d",
                            totalIngresado, precioProduto)
            );
        }

        this.vuelto = totalIngresado - precioProduto;
        this.monedasVuelto = calcularVuelto(this.vuelto);
    }

    private int obtenerPrecio(char producto) {
        switch (producto) {
            case 'A':
                return PRECIO_A;
            case 'B':
                return PRECIO_B;
            case 'C':
                return PRECIO_C;
            default:
                throw new IllegalArgumentException("Producto desconocido");
        }
    }

    private int calcularTotal(int[] monedas) {
        int total = 0;
        for (int moneda : monedas) {
            if (moneda != 10 && moneda != 50 && moneda != 100) {
                throw new IllegalArgumentException("Moneda inválida: $" + moneda);
            }
            total += moneda;
        }
        return total;
    }

    private List<Integer> calcularVuelto(int vuelto) {
        List<Integer> monedas = new ArrayList<>();

        // Monedas de $100
        while (vuelto >= 100) {
            monedas.add(100);
            vuelto -= 100;
        }

        // Monedas de $50
        while (vuelto >= 50) {
            monedas.add(50);
            vuelto -= 50;
        }

        // Monedas de $10
        while (vuelto >= 10) {
            monedas.add(10);
            vuelto -= 10;
        }

        // Si queda un resto (1-9), se redondea al próximo billete de $10
        if (vuelto > 0) {
            monedas.add(10);
        }

        return monedas;
    }

    public String obtenerResultado() {
        StringBuilder sb = new StringBuilder();

        sb.append(String.format("Elija producto: %c%n", producto));
        sb.append(String.format("Precio del producto: $%d%n", precioProduto));
        sb.append(String.format("Dinero ingresado: $%d%n", totalIngresado));
        sb.append(String.format("Vuelto: $%d%n", vuelto));
        sb.append("Monedas del vuelto:\n");

        for (int moneda : monedasVuelto) {
            sb.append("$").append(moneda).append("\n");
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
    public char getProducto() {
        return producto;
    }

    public int getPrecioProduto() {
        return precioProduto;
    }

    public int getTotalIngresado() {
        return totalIngresado;
    }

    public int getVuelto() {
        return vuelto;
    }

    public List<Integer> getMonedasVuelto() {
        return monedasVuelto;
    }
}
