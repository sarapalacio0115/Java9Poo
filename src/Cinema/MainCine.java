package Cinema;

public class MainCine {
    public static void main(String[] args) {

        Pelicula p1 = new Pelicula("Interstellar", "Ciencia Ficción", 169, 3);
        sala s1 = new sala("Sala 7", "IMAX", 5);

        reserva r1 = new reserva(p1, s1, "Sara");
        reserva r2 = new reserva(p1, s1, "Carlos");
        reserva r3 = new reserva(p1, s1, "Lucía");

        r1.procesarReserva();
        r2.procesarReserva();
        r3.procesarReserva();

        System.out.println("\n--- ESTADO FINAL ---\n");
        p1.mostrarInfo();
        s1.mostrarEstado();

        System.out.println("\nDetalles de reservas:");
        r1.mostrarDetalle();
        r2.mostrarDetalle();
        r3.mostrarDetalle();
    }
}
