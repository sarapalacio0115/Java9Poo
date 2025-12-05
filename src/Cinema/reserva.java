package Cinema;

public class reserva {
    private Pelicula pelicula;
    private sala sala;
    private String cliente;

    public reserva(Pelicula pelicula, sala sala, String cliente) {
        this.pelicula = pelicula;
        this.sala = sala;
        this.cliente = cliente;
    }

    public void procesarReserva() {
        System.out.println("\nProcesando reserva para " + cliente + "...");

        boolean entradaVendida = pelicula.venderEntrada();
        boolean asientoOcupado = sala.ocuparAsiento();

        if (entradaVendida && asientoOcupado) {
            System.out.println("Reserva completada con éxito.");
        } else {
            System.out.println("La reserva NO pudo completarse.");
        }
    }

    public void mostrarDetalle() {
        System.out.println("=== RESERVA ===");
        System.out.println("Cliente: " + cliente);
    }
}
