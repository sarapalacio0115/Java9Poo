package Cinema;

public class sala {
    private String id;
    private String tipo;
    private int capacidad;
    private int asientosOcupados;

    public sala(String id, String tipo, int capacidad) {
        this.id = id;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.asientosOcupados = 0;
    }

    public boolean ocuparAsiento() {
        if (asientosOcupados < capacidad) {
            asientosOcupados++;
            return true;
        } else {
            System.out.println("La sala " + id + " está llena.");
            return false;
        }
    }

    public void mostrarEstado() {
        System.out.println("=== SALA ===");
        System.out.println("ID: " + id);
        System.out.println("Tipo: " + tipo);
        System.out.println("Capacidad: " + capacidad);
        System.out.println("Ocupados: " + asientosOcupados);
    }
}
