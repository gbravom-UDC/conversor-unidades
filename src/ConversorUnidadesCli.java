package src;
// Cambio en feature/km-a-millas
import java.util.Locale;
import java.util.Scanner;

public class ConversorUnidadesCli {

    private final ConversorUnidades conversor = new ConversorUnidades();

    public void iniciar() {
        Locale.setDefault(Locale.US);
        try (Scanner scanner = new Scanner(System.in)) {
            boolean ejecutando = true;
            while (ejecutando) {
                mostrarMenu();
                String entrada = scanner.nextLine().trim();
                int opcion = parsearOpcion(entrada);

                switch (opcion) {
                    case 1 -> manejarKmAMillas(scanner);
                    case 2 -> manejarCelsiusAFahrenheit(scanner);
                    case 3 -> manejarKgALibras(scanner);
                    case 4 -> manejarCmAPulgadas(scanner);
                    case 5 -> {
                        System.out.println("Saliendo del programa...");
                        ejecutando = false;
                    }
                    default -> System.out.println("Opción no válida. Intente nuevamente.");
                }
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("=== Conversor de Unidades ===");
        System.out.println("1. Kilómetros a millas");
        System.out.println("2. Celsius a Fahrenheit");
        System.out.println("3. Kilogramos a libras");
        System.out.println("4. Centímetros a pulgadas");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private int parsearOpcion(String entrada) {
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private double leerNumero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(texto);
            } catch (NumberFormatException e) {
                System.out.println("Valor no válido. Ingrese un número.");
            }
        }
    }

    private void manejarKmAMillas(Scanner scanner) {
        double km = leerNumero(scanner, "Ingrese los kilómetros: ");
        double millas = conversor.convertirKilometrosAMillas(km);
        System.out.printf("%.0f kilómetros equivalen a %.2f millas%n", km, millas);
    }

    private void manejarCelsiusAFahrenheit(Scanner scanner) {
        double c = leerNumero(scanner, "Ingrese los grados Celsius: ");
        double f = conversor.convertirCelsiusAFahrenheit(c);
        System.out.printf("%.0f grados Celsius equivalen a %.0f grados Fahrenheit%n", c, f);
    }

    private void manejarKgALibras(Scanner scanner) {
        double kg = leerNumero(scanner, "Ingrese los kilogramos: ");
        double lb = conversor.convertirKilogramosALibras(kg);
        System.out.printf("%.0f kilogramos equivalen a %.2f libras%n", kg, lb);
    }

    private void manejarCmAPulgadas(Scanner scanner) {
        double cm = leerNumero(scanner, "Ingrese los centímetros: ");
        double pulg = conversor.convertirCentimetrosAPulgadas(cm);
        System.out.printf("%.0f centímetros equivalen a %.2f pulgadas%n", cm, pulg);
    }
}
