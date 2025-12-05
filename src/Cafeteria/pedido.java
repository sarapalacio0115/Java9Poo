package Cafeteria;

public class pedido {
    private int id;
    private producto producto;
    private int cantidad;
    private boolean entregado;

    public pedido(int id, producto producto, int cantidad) {
        this.id = id;
        this.producto = producto;
        this.cantidad = cantidad;
        this.entregado = false;
    }

    public void entregar() {
        if (!entregado) {
            producto.registrarVenta(cantidad);
            entregado = true;
            System.out.println("Pedido " + id + " entregado.");
        }
    }

    public double calcularTotal() {
        return cantidad * producto.getPrecio();
    }

    public void mostrarDetalle() {
        System.out.println("=== PEDIDO ===");
        System.out.println("ID: " + id);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Total: $" + calcularTotal());
        System.out.println("Entregado: " + entregado);
    }

    public boolean isEntregado() {
        return entregado;
    }

    public double getTotal() {
        return calcularTotal();
    }
}
