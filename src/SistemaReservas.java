import java.util.HashMap;

public class SistemaReservas {
    // Clave: Número de Vuelo (String), Valor: Objeto Vuelo
    private HashMap<String, Vuelo> vuelos;

    public SistemaReservas() {
        this.vuelos = new HashMap<>();
    }

    public void agregarVuelo(Vuelo vuelo) {
        vuelos.put(vuelo.getNumeroVuelo(), vuelo);
    }

    public Vuelo getVuelo(String numeroVuelo) {
        return vuelos.get(numeroVuelo);
    }

    // Lógica de Reserva Central
    public boolean reservarAsiento(String numVuelo, String codAsiento, Pasajero pasajero) {
        Vuelo vuelo = getVuelo(numVuelo);
        if (vuelo == null) {
            System.out.println("ERROR: Vuelo " + numVuelo + " no encontrado.");
            return false;
        }

        Asiento asiento = vuelo.buscarAsiento(codAsiento);
        if (asiento == null) {
            System.out.println("ERROR: Asiento " + codAsiento + " no existe en el vuelo " + numVuelo);
            return false;
        }

        if (asiento.isReservado()) {
            System.out.println("ERROR: Asiento " + codAsiento + " ya está ocupado.");
            return false;
        }

        // Si todo es válido, reservamos
        asiento.reservar(pasajero);
        return true;
    }

    // Método auxiliar para listar todos los vuelos disponibles
    public void listarVuelos() {
        if (vuelos.isEmpty()) {
            System.out.println("No hay vuelos registrados.");
            return;
        }
        System.out.println("\n--- Vuelos Disponibles ---");
        for (String num : vuelos.keySet()) {
            System.out.println("Vuelo: " + num + " (" + vuelos.get(num).getAsientos().size() + " asientos)");
        }
        System.out.println("--------------------------");
    }
}