public class Asiento {
    private String codigo; // Ej: "1A", "5C"
    private boolean reservado;
    private Pasajero pasajero; // Es nulo si no está reservado

    public Asiento(String codigo) {
        this.codigo = codigo;
        this.reservado = false;
        this.pasajero = null;
    }

    // Getters
    public String getCodigo() { return codigo; }
    public boolean isReservado() { return reservado; }
    public Pasajero getPasajero() { return pasajero; }

    // Métodos de control del estado (Encapsulación)
    public void reservar(Pasajero p) {
        if (reservado) {
            // En un sistema real, lanzarías una excepción aquí.
            System.out.println("ERROR: Asiento " + codigo + " ya está reservado.");
            return;
        }
        this.pasajero = p;
        this.reservado = true;
        System.out.println("Asiento " + codigo + " reservado para " + p.getNombre());
    }

    public void cancelarReserva() {
        this.pasajero = null;
        this.reservado = false;
        System.out.println("Reserva del asiento " + codigo + " cancelada.");
    }
}