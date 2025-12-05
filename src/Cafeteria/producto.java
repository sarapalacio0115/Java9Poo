package Cafeteria;

public class producto {
    private String nombre;
    private double precio;
    private int cantidadVendida;

    public producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadVendida = 0;
    }

    public void registrarVenta(int cantidad) {
        cantidadVendida += cantidad;
    }

    public void mostrarInfo() {
        System.out.println(nombre + " - Precio: $" + precio + " - Vendidos: " + cantidadVendida);
    }

    public double getPrecio() {
        return precio;
    }
}
