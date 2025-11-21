package models;

import java.util.Objects;

public class ItemCarro {

    private Producto producto;
    private int cantidad;

    public ItemCarro(Producto producto) {
        this.producto = producto;
        this.cantidad = 1;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void incrementarCantidad() {
        this.cantidad++;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemCarro that = (ItemCarro) o;

        return producto != null &&
                producto.getId() != null &&
                producto.getId().equals(that.producto.getId());
    }

    @Override
    public int hashCode() {
        return producto != null && producto.getId() != null
                ? producto.getId().hashCode()
                : 0;
    }

    public void aumentarCantidad() {
    }

    public void setCantidad(int i) {
    }

    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }
}
