package Models;

public final class DesgloseDinero extends Conversion {
    private final double cantidad;
    private final int billetes100;
    private final int billetes50;
    private final int billetes20;
    private final int monedas10;
    private final int monedas5;
    private final int monedas050;
    private final int monedas1;
    private final int totalBilletes;
    private final int totalMonedas;

    public DesgloseDinero(double cantidad) {
        // Validar rango
        if (cantidad < 0 || cantidad >= 4500) {
            throw new IllegalArgumentException("La cantidad debe estar entre 0 y 4499.99");
        }

        this.cantidad = cantidad;

        // Convertir a centavos
        int centavos = (int) Math.round(cantidad * 100);

        // Billetes de $100 = 10000 centavos
        this.billetes100 = centavos / 10000;
        centavos %= 10000;

        // Billetes de $50 = 5000 centavos
        this.billetes50 = centavos / 5000;
        centavos %= 5000;

        // Billetes de $20 = 2000 centavos
        this.billetes20 = centavos / 2000;
        centavos %= 2000;

        // Monedas de $10 = 1000 centavos
        this.monedas10 = centavos / 1000;
        centavos %= 1000;

        // Monedas de $5 = 500 centavos
        this.monedas5 = centavos / 500;
        centavos %= 500;

        // Monedas de $0.50 = 50 centavos
        this.monedas050 = centavos / 50;
        centavos %= 50;

        // Monedas de $1 = 100 centavos (lo que sobra se redondea a monedas de $1)
        this.monedas1 = (centavos + 99) / 100;  // Redondea hacia arriba

        this.totalBilletes = billetes100 + billetes50 + billetes20;
        this.totalMonedas = monedas10 + monedas5 + monedas050 + monedas1;
    }

    @Override
    public double convertir(double valor) {
        return valor;
    }

    @Override
    public String obtenerMensajeConversion(double valorOriginal, double valorConvertido) {
        return "";
    }

    public String obtenerDesglose() {
        return String.format(
                "DESGLOSE DE $%.2f%n" +
                        "BILLETES:%n" +
                        "  Billetes de $100.00: %d%n" +
                        "  Billetes de $50.00:  %d%n" +
                        "  Billetes de $20.00:  %d%n" +
                        "  Total billetes: %d%n%n" +
                        "MONEDAS:%n" +
                        "  Monedas de $10:      %d%n" +
                        "  Monedas de $5:       %d%n" +
                        "  Monedas de $1:       %d%n" +
                        "  Monedas de $0.50:    %d%n" +
                        "  Total monedas: %d%n" +
                        "TOTAL DE BILLETES Y MONEDAS: %d",
                cantidad, billetes100, billetes50, billetes20, totalBilletes,
                monedas10, monedas5, monedas050, monedas1, totalMonedas,
                totalBilletes + totalMonedas
        );
    }

    /**
     * Obtiene un resumen breve del desglose
     *
     * @return resumen con totales
     */
    public String obtenerResumen() {
        return String.format(
                "Cantidad: $%.2f%n" +
                        "Total de billetes: %d%n" +
                        "Total de monedas: %d%n" +
                        "Total de piezas: %d",
                cantidad, totalBilletes, totalMonedas, totalBilletes + totalMonedas
        );
    }

    // Getters
    public double getCantidad() {
        return cantidad;
    }

    public int getBilletes100() {
        return billetes100;
    }

    public int getBilletes50() {
        return billetes50;
    }

    public int getBilletes20() {
        return billetes20;
    }

    public int getMonedas10() {
        return monedas10;
    }

    public int getMonedas5() {
        return monedas5;
    }

    public int getMonedas050() {
        return monedas050;
    }

    public int getMonedas1() {
        return monedas1;
    }

    public int getTotalBilletes() {
        return totalBilletes;
    }

    public int getTotalMonedas() {
        return totalMonedas;
    }
}
