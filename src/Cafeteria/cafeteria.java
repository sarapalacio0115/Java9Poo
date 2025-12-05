package Cafeteria;

import java.util.ArrayList;

public class cafeteria {
    private String nombre;
    private ArrayList<pedido> pedidos;

    public cafeteria(String nombre) {
        this.nombre = nombre;
        this.pedidos = new ArrayList<>();
    }

    public void agregarPedido(pedido p) {
        pedidos.add(p);
    }

    public void mostrarPedidos() {
        for (pedido p : pedidos) {
            p.mostrarDetalle();
        }
    }

    public void mostrarVentasTotales() {
        double total = 0;

        for (pedido p : pedidos) {
            if (p.isEntregado()) {
                total += p.getTotal();
            }
        }

        System.out.println("\nVentas totales: $" + total);
    }
}
