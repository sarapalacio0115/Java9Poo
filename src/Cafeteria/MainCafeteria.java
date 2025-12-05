package Cafeteria;

public class MainCafeteria {
    public static void main(String[] args) {
        producto cafe = new producto("Café", 4000);
        producto te = new producto("Té", 3000);
        producto pastel = new producto("Pastel", 7000);

        pedido p1 = new pedido(1, cafe, 2);
        pedido p2 = new pedido(2, te, 1);
        pedido p3 = new pedido(3, pastel, 3);

        cafeteria cafeteria = new cafeteria("Café Central");

        cafeteria.agregarPedido(p1);
        cafeteria.agregarPedido(p2);
        cafeteria.agregarPedido(p3);

        p1.entregar();
        p3.entregar();

        System.out.println("\n--- Detalles de pedidos ---");
        cafeteria.mostrarPedidos();

        cafeteria.mostrarVentasTotales();

        System.out.println("\n--- Productos vendidos ---");
        cafe.mostrarInfo();
        te.mostrarInfo();
        pastel.mostrarInfo();
    }
}
