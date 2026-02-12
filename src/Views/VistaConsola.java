package Views;

import java.util.Scanner;

public class VistaConsola {
    private final Scanner scanner = new Scanner(System.in);
    private static final String SEPARADOR = "-".repeat(10);

    public double pedirDato(String mensaje) {
        System.out.print(mensaje);
        try {
            return scanner.nextDouble();
        } catch (Exception e) {
            scanner.nextLine();
            System.out.println("Error: Ingrese un número válido");
            return pedirDato(mensaje);
        }
    }

    public int pedirDatoEntero(String mensaje) {
        System.out.print(mensaje);
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine(); // Limpiar el buffer
            System.out.println("Error: Ingrese un número entero válido");
            return pedirDatoEntero(mensaje);
        }
    }

    public String pedirTexto(String mensaje) {
        System.out.print(mensaje);
        if (scanner.hasNextLine()) {
            String linea = scanner.nextLine();
            if (linea.isEmpty()) {
                return scanner.nextLine();
            } else {
                return linea;
            }
        }
        return "";
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarError(String mensaje) {
        System.err.println("Error: " + mensaje);
    }

    public void mostrarExito(String mensaje) {
        System.out.println("Éxito: " + mensaje);
    }

    public void mostrarInfo(String mensaje) {
        System.out.println("Info: " + mensaje);
    }

    public int mostrarMenu(String titulo, String[] opciones) {
        System.out.println("\n" + SEPARADOR);
        System.out.println(titulo);
        System.out.println(SEPARADOR);

        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }

        int opcion;
        do {
            opcion = pedirDatoEntero("\nSeleccione una opción (1-" + opciones.length + "): ");
            if (opcion < 1 || opcion > opciones.length) {
                mostrarError("Opción inválida. Intente de nuevo.");
            }
        } while (opcion < 1 || opcion > opciones.length);

        return opcion;
    }

    public void mostrarSeparador() {
        System.out.println(SEPARADOR);
    }

    public void pausa() {
        System.out.println("\nPresione Enter para continuar...");
        scanner.nextLine();
    }

    public void limpiarPantalla() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    public void cerrar() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
