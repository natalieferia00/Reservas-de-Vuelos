import java.util.ArrayList;
import java.util.List;

public class Vuelo {
    private String numeroVuelo;
    private List<Asiento> asientos;
    private final int totalAsientos;

    public Vuelo(String numeroVuelo, int filas, int asientosPorFila) {
        this.numeroVuelo = numeroVuelo;
        this.totalAsientos = filas * asientosPorFila;
        this.asientos = new ArrayList<>(totalAsientos);
        inicializarAsientos(filas, asientosPorFila);
    }

    private void inicializarAsientos(int filas, int asientosPorFila) {
        char[] columnas = {'A', 'B', 'C', 'D', 'E', 'F'}; // Simplificado para 6 asientos por fila
        for (int i = 1; i <= filas; i++) {
            for (int j = 0; j < asientosPorFila; j++) {
                String codigo = String.valueOf(i) + columnas[j];
                asientos.add(new Asiento(codigo));
            }
        }
    }

    // Getters
    public String getNumeroVuelo() { return numeroVuelo; }
    public List<Asiento> getAsientos() { return asientos; }

    public Asiento buscarAsiento(String codigo) {
        for (Asiento asiento : asientos) {
            if (asiento.getCodigo().equalsIgnoreCase(codigo)) {
                return asiento;
            }
        }
        return null; // Asiento no encontrado
    }

    // Método principal para mostrar el mapa del vuelo (Lógica visual)
    public void mostrarMapaAsientos() {
        System.out.println("\n--- Mapa de Asientos Vuelo " + numeroVuelo + " ---");
        int asientosPorFila = 6; // Coincide con el arreglo 'columnas'
        for (int i = 0; i < asientos.size(); i++) {
            Asiento a = asientos.get(i);
            String estado = a.isReservado() ? "[X]" : "[O]"; // X = Ocupado, O = Disponible
            System.out.print(a.getCodigo() + estado + " ");

            if ((i + 1) % asientosPorFila == 0) {
                System.out.println(); // Salto de línea al final de la fila
            }
        }
        System.out.println("------------------------------------");
    }
}