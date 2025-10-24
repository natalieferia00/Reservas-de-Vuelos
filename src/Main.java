import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SistemaReservas sistema = new SistemaReservas();
        int opcion;

        // Inicialización de datos de prueba
        sistema.agregarVuelo(new Vuelo("IBZ-401", 5, 6)); // 5 filas, 6 asientos/fila (A-F)
        sistema.agregarVuelo(new Vuelo("NYC-105", 10, 4)); // 10 filas, 4 asientos/fila (A-D)

        System.out.println("✈️ Bienvenido al Sistema de Reservas de Vuelos ✈️");

        do {
            mostrarMenu();
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea

                switch (opcion) {
                    case 1:
                        sistema.listarVuelos();
                        break;
                    case 2:
                        mostrarAsientos(sistema, scanner);
                        break;
                    case 3:
                        reservarAsiento(sistema, scanner);
                        break;
                    case 4:
                        cancelarReserva(sistema, scanner);
                        break;
                    case 0:
                        System.out.println("Saliendo del sistema. ¡Gracias!");
                        break;
                    default:
                        System.out.println("Opción no válida. Inténtelo de nuevo.");
                }
            } else {
                System.out.println("Entrada no válida. Por favor, introduzca un número.");
                scanner.nextLine(); // Limpiar la entrada inválida
                opcion = -1;
            }
        } while (opcion != 0);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Listar Vuelos Disponibles");
        System.out.println("2. Mostrar Mapa de Asientos de un Vuelo");
        System.out.println("3. Realizar Reserva");
        System.out.println("4. Cancelar Reserva");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void mostrarAsientos(SistemaReservas sistema, Scanner scanner) {
        System.out.print("Ingrese el número de vuelo (Ej: IBZ-401): ");
        String numVuelo = scanner.nextLine().toUpperCase();

        Vuelo vuelo = sistema.getVuelo(numVuelo);
        if (vuelo != null) {
            vuelo.mostrarMapaAsientos();
        } else {
            System.out.println("Vuelo no encontrado.");
        }
    }

    private static void reservarAsiento(SistemaReservas sistema, Scanner scanner) {
        System.out.print("Ingrese el número de vuelo: ");
        String numVuelo = scanner.nextLine().toUpperCase();

        System.out.print("Ingrese el código de asiento (Ej: 3C): ");
        String codAsiento = scanner.nextLine().toUpperCase();

        System.out.print("Ingrese el nombre del pasajero: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingrese el ID del pasajero: ");
        String idPasajero = scanner.nextLine();

        Pasajero pasajero = new Pasajero(nombre, idPasajero);

        // La lógica de reserva se maneja en SistemaReservas
        sistema.reservarAsiento(numVuelo, codAsiento, pasajero);
    }

    private static void cancelarReserva(SistemaReservas sistema, Scanner scanner) {
        System.out.print("Ingrese el número de vuelo: ");
        String numVuelo = scanner.nextLine().toUpperCase();

        System.out.print("Ingrese el código de asiento a cancelar: ");
        String codAsiento = scanner.nextLine().toUpperCase();

        Vuelo vuelo = sistema.getVuelo(numVuelo);
        if (vuelo != null) {
            Asiento asiento = vuelo.buscarAsiento(codAsiento);
            if (asiento != null && asiento.isReservado()) {
                asiento.cancelarReserva();
            } else if (asiento != null && !asiento.isReservado()) {
                System.out.println("El asiento " + codAsiento + " no tiene una reserva activa.");
            } else {
                System.out.println("Asiento no encontrado en el vuelo " + numVuelo);
            }
        } else {
            System.out.println("Vuelo no encontrado.");
        }
    }
}