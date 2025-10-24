public class Pasajero {
    private String nombre;
    private String idPasajero; // Podría ser un DNI o Pasaporte

    public Pasajero(String nombre, String idPasajero) {
        this.nombre = nombre;
        this.idPasajero = idPasajero;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public String getIdPasajero() { return idPasajero; }

    @Override
    public String toString() {
        return nombre + " (ID: " + idPasajero + ")";
    }
}